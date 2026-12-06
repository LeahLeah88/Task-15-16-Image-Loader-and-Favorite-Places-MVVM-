package com.example.favoriteplaces

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.RadioButton
import android.widget.LinearLayout
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import com.example.favoriteplaces.databinding.FragmentPlacesBinding

class PlacesFragment : Fragment() {
    private var _binding: FragmentPlacesBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: PlacesAdapter
    private var touchHelper: ItemTouchHelper? = null
    private var undoSnackbar: Snackbar? = null
    private val viewModel: PlacesViewModel by viewModels()
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentPlacesBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = PlacesAdapter(::showEditDialog) { viewModel.toggle(it.id) }
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
        viewModel.places.observe(viewLifecycleOwner) { adapter.submitPlaces(it) }
        touchHelper = ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(
            ItemTouchHelper.UP or ItemTouchHelper.DOWN,
            ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            override fun onMove(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder,
                                target: RecyclerView.ViewHolder): Boolean {
                return viewModel.move(viewHolder.bindingAdapterPosition, target.bindingAdapterPosition)
            }
            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.bindingAdapterPosition
                val removed = viewModel.remove(position) ?: return
                undoSnackbar?.dismiss()
                undoSnackbar = Snackbar.make(binding.root, "Место удалено", Snackbar.LENGTH_LONG)
                    .setAnchorView(binding.fab)
                    .setAction("Отменить") { viewModel.restore(removed, position) }
                undoSnackbar?.show()
            }
        }).also { it.attachToRecyclerView(binding.recyclerView) }
        binding.fab.setOnClickListener { showAddDialog() }
    }
    private fun showEditDialog(place: Place) {
        val input = EditText(requireContext()).apply {
            setSingleLine(true)
            setText(place.title)
            setSelection(text.length)
        }
        val dialog = AlertDialog.Builder(requireContext())
            .setTitle("Изменить название")
            .setView(input)
            .setPositiveButton("Сохранить", null)
            .setNegativeButton("Отмена", null)
            .create()
        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val title = input.text.toString().trim()
                if (title.isEmpty()) {
                    input.error = "Введите название"
                } else {
                    viewModel.rename(place.id, title)
                    dialog.dismiss()
                }
            }
        }
        dialog.show()
    }

    private fun showAddDialog() {
        val context = requireContext()
        val content = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            val pad = (24 * resources.displayMetrics.density).toInt()
            setPadding(pad, 0, pad, 0)
        }
        val input = EditText(context).apply { hint = "Название места"; setSingleLine(true) }
        val normal = RadioButton(context).apply { id = View.generateViewId(); text = "Обычная карточка" }
        val featured = RadioButton(context).apply { id = View.generateViewId(); text = "Большая карточка" }
        val choices = RadioGroup(context).apply { addView(normal); addView(featured); check(normal.id) }
        content.addView(input)
        content.addView(choices)
        val dialog = AlertDialog.Builder(context).setTitle("Добавить место")
            .setView(content).setPositiveButton("Добавить", null).setNegativeButton("Отмена", null).create()
        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val title = input.text.toString().trim()
                if (title.isEmpty()) { input.error = "Введите название"; return@setOnClickListener }
                val type = if (choices.checkedRadioButtonId == featured.id) Place.TYPE_FEATURED else Place.TYPE_NORMAL
                viewModel.add(title, type)
                binding.recyclerView.smoothScrollToPosition(viewModel.places.value.orEmpty().lastIndex)
                dialog.dismiss()
            }
        }
        dialog.show()
    }
    override fun onDestroyView() {
        undoSnackbar?.dismiss()
        undoSnackbar = null
        touchHelper?.attachToRecyclerView(null)
        touchHelper = null
        binding.recyclerView.adapter = null
        _binding = null
        super.onDestroyView()
    }
}
