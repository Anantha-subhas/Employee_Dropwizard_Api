class AttendanceList {
    private val records = mutableListOf<AttendanceRecord>()

    fun addAttendance(record: AttendanceRecord) {
        records.add(record)
    }

    fun getAttendanceByEmployee(id: String): List<AttendanceRecord> {
        return records.filter { it.employeeId == id }
    }

    fun getAll(): List<AttendanceRecord> {
        return records
    }
}
