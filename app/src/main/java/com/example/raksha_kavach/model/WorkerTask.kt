package com.example.raksha_kavach.model

data class WorkerTask(
    val id: String,
    val name: String,
    val mandatoryGear: List<SafetyGear>
)

object TaskRepository {
    val tasks = listOf(
        WorkerTask("1", "Welding", listOf(SafetyGear.HELMET, SafetyGear.GLOVES, SafetyGear.BOOTS, SafetyGear.FACE_SHIELD)),
        WorkerTask("2", "Height Work", listOf(SafetyGear.HELMET, SafetyGear.BOOTS, SafetyGear.HARNESS)),
        WorkerTask("3", "Digging Trench", listOf(SafetyGear.HELMET, SafetyGear.GLOVES, SafetyGear.BOOTS))
    )

    fun getTaskById(id: String): WorkerTask? {
        return tasks.find { it.id == id }
    }
}
