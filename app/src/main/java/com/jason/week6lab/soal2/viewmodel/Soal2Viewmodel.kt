package com.jason.week6lab.soal2.viewmodel

import androidx.lifecycle.ViewModel
import com.jason.week6lab.soal2.dummydata.ProfileData
import com.jason.week6lab.soal2.model.Icon
import com.jason.week6lab.soal2.model.User
import com.jason.week6lab.soal2.model.Workout
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class WorkoutFormState(
    val title: String = "",
    val type: String = "",
    val calories: String = "",
    val icon: Icon? = null
) {
    val isFormValid: Boolean
        get() = title.isNotBlank() && type.isNotBlank() && calories.isNotBlank() && icon != null
}

class Soal2Viewmodel : ViewModel() {

    private val _users = MutableStateFlow(ProfileData.users)
    private val _workouts = MutableStateFlow<List<Workout>>(emptyList())

    val users: StateFlow<List<User>> = _users.asStateFlow()
    val workouts: StateFlow<List<Workout>> = _workouts.asStateFlow()

    private val _profileUser = MutableStateFlow(ProfileData.users.first())
    val profileUser: StateFlow<User> = _profileUser.asStateFlow()

    private val _isAddingWorkout = MutableStateFlow(false)
    val isAddingWorkout: StateFlow<Boolean> = _isAddingWorkout.asStateFlow()

    private val _state = MutableStateFlow(WorkoutFormState())
    val state: StateFlow<WorkoutFormState> = _state.asStateFlow()

    fun getDisplayName(user: User): String {
        val nameParts = user.username.split(" ")
        return if (nameParts.size > 1) {
            "${nameParts[0]} ${nameParts[1].first()}."
        } else {
            user.username
        }
    }

    fun toggleFriendship(user: User) {
        _users.update { currentUserList ->
            val updatedList = currentUserList.map {
                if (it.username == user.username) {
                    it.copy(isFriend = !it.isFriend)
                } else {
                    it
                }
            }
            _profileUser.update { it.copy(friendsAmount = updatedList.count { it.isFriend }) }
            updatedList
        }
    }

    fun showAddWorkoutForm() {
        _isAddingWorkout.value = true
    }

    fun hideAddWorkoutForm() {
        _isAddingWorkout.value = false
    }

    fun onTitleChange(title: String) {
        _state.update { it.copy(title = title) }
    }

    fun onTypeChange(type: String) {
        _state.update { it.copy(type = type) }
    }

    fun onCaloriesChange(calories: String) {
        _state.update { it.copy(calories = calories) }
    }

    fun onIconSelected(icon: Icon) {
        _state.update { it.copy(icon = icon) }
    }

    fun saveWorkout() {
        val currentState = _state.value
        if (currentState.isFormValid) {
            val newWorkout = Workout(
                icon = currentState.icon!!.image,
                name = currentState.title,
                description = currentState.type,
                calories = currentState.calories.toInt(),
                isWorkoutAdded = true
            )
            _profileUser.update { it.copy(workoutAmount = it.workoutAmount + newWorkout) }
            _state.value = WorkoutFormState()
            hideAddWorkoutForm()
        }
    }

    fun removeWorkout(workout: Workout) {
        _profileUser.update { it.copy(workoutAmount = it.workoutAmount.filterNot { it.name == workout.name }) }
    }
}