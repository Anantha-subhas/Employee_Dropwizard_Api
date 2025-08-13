import com.fasterxml.jackson.annotation.JsonFormat
import java.time.LocalDate
import java.time.LocalTime

data class AttendanceRecord(
    val employeeId: String,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    val date: LocalDate,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    var checkInTime: LocalTime? = null,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    var checkOutTime: LocalTime? = null,

    var totalWorkingHours: String? = null
)
