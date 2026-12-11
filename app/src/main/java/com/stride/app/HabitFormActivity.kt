package com.stride.app

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.stride.app.domain.model.Habit
import com.stride.app.domain.model.HabitFrequency
import com.stride.app.util.Util
import com.stride.app.viewmodel.HabitViewModel
import java.time.LocalDate
import kotlinx.coroutines.launch

class HabitFormActivity : AppCompatActivity() {

    private lateinit var txtName: EditText
    private lateinit var txtSearch: EditText
    private lateinit var tvTitle: TextView
    private lateinit var btnDelete: TextView
    private lateinit var tvDaily: TextView
    private lateinit var tvWeekly: TextView
    private lateinit var hexLabel: TextView
    private lateinit var iconOptions: List<View>
    private lateinit var colorOptions: List<View>

    private var isEditMode = false
    private var editingHabit: Habit? = null
    private var selectedIcon = "drop"
    private var selectedColor = "#007AFF"
    private var selectedFrequency = HabitFrequency.DAILY

    private val iconKeys = listOf("drop", "activity", "book", "sun", "leaf")
    private val colorValues = listOf("#007AFF", "#00C7FF", "#FBBF24", "#30D158")

    private val habitViewModel: HabitViewModel by viewModels {
        HabitViewModel.Factory(application)
    }

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_habit_form)

        txtName = findViewById(R.id.habitNameInput)
        txtSearch = findViewById(R.id.searchInput)
        tvTitle = findViewById(R.id.formTitle)
        btnDelete = findViewById(R.id.deleteButton)
        tvDaily = findViewById(R.id.frequencyDaily)
        tvWeekly = findViewById(R.id.frequencyWeekly)
        hexLabel = findViewById(R.id.hexLabel)

        val btnSave = findViewById<TextView>(R.id.saveButton)
        val btnCancel = findViewById<TextView>(R.id.cancelButton)
        val btnSearch = findViewById<View>(R.id.searchButton)
        val rowPlace = findViewById<View>(R.id.placeRow)

        iconOptions = listOf(
            findViewById(R.id.iconDrop),
            findViewById(R.id.iconActivity),
            findViewById(R.id.iconBook),
            findViewById(R.id.iconSun),
            findViewById(R.id.iconLeaf)
        )

        colorOptions = listOf(
            findViewById(R.id.colorBlueRing),
            findViewById(R.id.colorCyanRing),
            findViewById(R.id.colorGoldRing),
            findViewById(R.id.colorGreenRing)
        )

        for (i in iconOptions.indices) {
            iconOptions[i].setOnClickListener {
                selectIcon(iconKeys[i])
            }
        }

        for (i in colorOptions.indices) {
            colorOptions[i].setOnClickListener {
                selectColor(colorValues[i])
            }
        }

        tvDaily.setOnClickListener {
            selectFrequency(HabitFrequency.DAILY)
        }

        tvWeekly.setOnClickListener {
            selectFrequency(HabitFrequency.WEEKLY)
        }

        btnCancel.setOnClickListener {
            finish()
        }

        rowPlace.setOnClickListener {
            Util.openActivity(this, LocationPickerActivity::class.java)
        }

        btnSearch.setOnClickListener {
            searchHabit(txtSearch.text.toString().trim())
        }

        btnSave.setOnClickListener {
            if (isEditMode) {
                Util.showDialogCondition(this, getString(R.string.TextSaveQuestion)) {
                    saveHabit()
                }
            } else {
                saveHabit()
            }
        }

        btnDelete.setOnClickListener {
            Util.showDialogCondition(this, getString(R.string.TextDeleteQuestion)) {
                deleteHabit()
            }
        }

        selectIcon("drop")
        selectColor("#007AFF")
        selectFrequency(HabitFrequency.DAILY)
    }

    private fun selectIcon(icon: String) {

        selectedIcon = icon

        for (i in iconOptions.indices) {
            if (iconKeys[i] == selectedIcon) {
                iconOptions[i].setBackgroundResource(R.drawable.bg_icon_option_selected)
            } else {
                iconOptions[i].setBackgroundResource(R.drawable.bg_icon_option)
            }
        }
    }

    private fun selectColor(color: String) {

        selectedColor = color

        for (i in colorOptions.indices) {
            if (colorValues[i] == selectedColor) {
                colorOptions[i].setBackgroundResource(R.drawable.bg_dot_ring)
            } else {
                colorOptions[i].setBackgroundResource(0)
            }
        }

        hexLabel.text = selectedColor
    }

    private fun selectFrequency(frequency: HabitFrequency) {

        selectedFrequency = frequency

        if (selectedFrequency == HabitFrequency.DAILY) {
            tvDaily.setBackgroundResource(R.drawable.bg_segment_selected)
            tvDaily.setTextColor(getColor(R.color.stride_on_accent))
            tvWeekly.setBackgroundResource(0)
            tvWeekly.setTextColor(getColor(R.color.stride_muted))
        } else {
            tvWeekly.setBackgroundResource(R.drawable.bg_segment_selected)
            tvWeekly.setTextColor(getColor(R.color.stride_on_accent))
            tvDaily.setBackgroundResource(0)
            tvDaily.setTextColor(getColor(R.color.stride_muted))
        }
    }

    private fun searchHabit(name: String) {

        if (name.isBlank()) {
            return
        }

        val progressDialog = Util.showProgressDialog(this, getString(R.string.TextLoading))

        lifecycleScope.launch {
            try {
                val habit = habitViewModel.getHabitByName(name)

                if (habit != null) {
                    isEditMode = true
                    editingHabit = habit
                    txtName.setText(habit.name)
                    selectIcon(habit.icon)
                    selectColor(habit.color)
                    selectFrequency(habit.frequency)
                    tvTitle.setText(R.string.TextFormEditTitle)
                    btnDelete.visibility = View.VISIBLE
                } else {
                    Toast.makeText(this@HabitFormActivity,
                        getString(R.string.TextDataNoFound), Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@HabitFormActivity, e.message.toString(),
                    Toast.LENGTH_LONG).show()
            } finally {
                progressDialog.dismiss()
            }
        }
    }

    private fun isValidationData(): Boolean {
        return Util.isValidName(txtName.text.toString())
    }

    private fun saveHabit() {

        if (!isValidationData()) {
            Toast.makeText(this, getString(R.string.TextNameRequiredError),
                Toast.LENGTH_LONG).show()
            return
        }

        val progressDialog = Util.showProgressDialog(this, getString(R.string.TextSaving))

        lifecycleScope.launch {
            try {
                val name = txtName.text.toString().trim()
                val existingHabit = habitViewModel.getHabitByName(name)
                val editingId = editingHabit?.id ?: 0

                if (existingHabit != null && (!isEditMode || existingHabit.id != editingId)) {
                    progressDialog.dismiss()
                    Toast.makeText(this@HabitFormActivity,
                        getString(R.string.TextDuplicateData), Toast.LENGTH_LONG).show()
                } else {
                    val habit: Habit

                    if (isEditMode && editingHabit != null) {
                        val current = editingHabit!!
                        habit = Habit(current.id, name, selectedIcon, selectedColor,
                            selectedFrequency, current.createdAt, current.placeName,
                            current.latitude, current.longitude)
                    } else {
                        habit = Habit(0, name, selectedIcon, selectedColor,
                            selectedFrequency, LocalDate.now())
                    }

                    val message = if (isEditMode) {
                        getString(R.string.TextHabitUpdated)
                    } else {
                        getString(R.string.TextHabitSaved)
                    }

                    val onCompleteCallback = {
                        progressDialog.dismiss()
                        cleanScreen()
                        Toast.makeText(this@HabitFormActivity, message,
                            Toast.LENGTH_LONG).show()
                    }

                    if (!isEditMode) {
                        habitViewModel.saveHabit(habit, onCompleteCallback)
                    } else {
                        habitViewModel.updateHabit(habit, onCompleteCallback)
                    }
                }
            } catch (e: Exception) {
                progressDialog.dismiss()
                Toast.makeText(this@HabitFormActivity, e.message.toString(),
                    Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun deleteHabit() {

        val habit = editingHabit

        if (habit == null) {
            return
        }

        val progressDialog = Util.showProgressDialog(this, getString(R.string.TextDeleting))

        habitViewModel.removeHabit(habit.id) {
            progressDialog.dismiss()
            cleanScreen()
            Toast.makeText(this, getString(R.string.TextHabitDeleted),
                Toast.LENGTH_LONG).show()
        }
    }

    private fun cleanScreen() {

        isEditMode = false
        editingHabit = null
        txtName.setText("")
        txtSearch.setText("")
        selectIcon("drop")
        selectColor("#007AFF")
        selectFrequency(HabitFrequency.DAILY)
        tvTitle.setText(R.string.TextFormNewTitle)
        btnDelete.visibility = View.INVISIBLE
    }
}
