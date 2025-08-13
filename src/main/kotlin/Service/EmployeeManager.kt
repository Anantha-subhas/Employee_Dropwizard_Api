import java.time.LocalDate
import java.time.LocalTime
import java.time.Duration

class EmployeeManager {
    private val employees = mutableListOf<Employee>()
    private val attendanceRecords = mutableListOf<AttendanceRecord>()

    fun getAll(): List<Employee> = employees

    fun deleteById(id: String): Boolean {
        return employees.removeIf { it.id == id }
    }

    fun add(employee: Employee): Employee {
        employees.add(employee)
        return employee
    }
    fun getById(id: String): Employee? {
        return employees.find { it.id == id }
    }

    fun findById(id: String) = employees.find { it.id == id }

    fun checkIn(id: String, date: LocalDate, time: LocalTime): String? {
        val emp = findById(id) ?: return "Employee not found"

        if (date.isAfter(LocalDate.now())) return "Date cannot be in the future"

        val existing = attendanceRecords.find { it.employeeId == id && it.date == date }
        if (existing != null && existing.checkInTime != null) return "Already checked in for this date"

        if (existing == null) {
            attendanceRecords.add(
                AttendanceRecord(
                    employeeId = emp.id,
                    date = date,
                    checkInTime = time
                )
            )
        } else {
            existing.checkInTime = time
        }
        return null
    }

    fun checkOut(id: String, date: LocalDate, time: LocalTime): String? {
        val emp = findById(id) ?: return "Employee not found"

        val record = attendanceRecords.find { it.employeeId == id && it.date == date }
            ?: return "No check-in found for this date"

        if (record.checkInTime == null) return "Cannot check out without check-in"
        if (date != record.date) return "Check-out date must match check-in date"
        if (time.isBefore(record.checkInTime)) return "Check-out time must be after check-in time"
        if (record.checkOutTime != null) return "Already checked out for this date"

        record.checkOutTime = time
        record.totalWorkingHours = calculateWorkingHours(record.checkInTime!!, time)
        return null
    }

    fun getAttendanceByEmployee(id: String): List<AttendanceRecord> {
        return attendanceRecords.filter { it.employeeId == id }
    }

    private fun calculateWorkingHours(checkIn: LocalTime, checkOut: LocalTime): String {
        val duration = Duration.between(checkIn, checkOut)
        val hours = duration.toHours()
        val minutes = duration.toMinutesPart()
        return String.format("%02d:%02d", hours, minutes)
    }
    fun calculateTotalWorkingHours(employeeId: String, startDate: LocalDate, endDate: LocalDate): String {
        val totalMinutesWorked = attendanceRecords
            .filter { record ->
                record.employeeId == employeeId &&
                        record.totalWorkingHours != null &&
                        !record.date.isBefore(startDate) &&
                        !record.date.isAfter(endDate)
            }
            .sumOf { record ->
                record.totalWorkingHours!!
                    .split(":")
                    .let { (hours, minutes) ->
                        hours.toLong() * 60 + minutes.toLong()
                    }
            }

        return String.format("%02d:%02d", totalMinutesWorked / 60, totalMinutesWorked % 60)
    }

}
