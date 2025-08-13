import javax.ws.rs.*
import javax.ws.rs.core.MediaType
import javax.ws.rs.core.Response
import java.time.LocalDate
import java.time.LocalTime
import org.slf4j.LoggerFactory

@Path("/employees")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
class EmployeeResource(private val dao: EmployeeManager) {
    private val logger = LoggerFactory.getLogger(EmployeeResource::class.java)

    @GET
    fun getAll(): List<Employee> = dao.getAll()

    @GET
    @Path("/{id}")
    fun getById(@PathParam("id") id: String): Response {
        logger.info("Fetching employee with ID {}", id)

        val employee = dao.getById(id)
        return if (employee != null) {
            logger.info("Found employee: {}", employee)
            Response.ok(employee).build()
        } else {
            logger.warn("No employee found with ID {}", id)
            Response.status(Response.Status.NOT_FOUND)
                .entity(mapOf("error" to "Employee with ID $id not found"))
                .build()
        }
    }


    @DELETE
    @Path("/{id}")
    fun deleteById(@PathParam("id") id: String): Response {
        logger.info("Deleting employee with ID {}", id)

        val deleted = dao.deleteById(id)
        return if (deleted) {
            logger.info("Successfully deleted employee with ID {}", id)
            Response.noContent().build()
        } else {
            logger.warn("No employee found with ID {}", id)
            Response.status(Response.Status.NOT_FOUND)
                .entity(mapOf("error" to "Employee with ID $id not found"))
                .build()
        }
    }



//    @POST
//    @Consumes(MediaType.APPLICATION_JSON)
//    fun addEmployee(req: EmployeeRequest): Response {
//        val emp = Employee(
//            firstName = req.firstName,
//            lastName = req.lastName,
//            role = req.role,
//            department = req.department
//        )
//        dao.add(emp)
//        logger.debug("Employee added to database with ID: {}", emp.id)
//
//        return Response.status(Response.Status.CREATED).entity(emp).build()
//    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    fun addEmployee(req: EmployeeRequest): Response {
        return try {
            val emp = Employee(
                firstName = req.firstName,
                lastName = req.lastName,
                role = req.role,
                department = req.department
            )
            dao.add(emp)
            logger.debug("Employee added to database with ID: {}", emp.id)

            Response.status(Response.Status.CREATED).entity(emp).build()
        } catch (e: IllegalArgumentException) {
            logger.warn("Invalid employee data: {}", e.message)
            Response.status(Response.Status.BAD_REQUEST)
                .entity(mapOf("error" to e.message))
                .build()
        } catch (e: Exception) {
            logger.error("Unexpected error while adding employee", e)
            Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(mapOf("error" to "Unexpected error occurred"))
                .build()
        }
    }


    @POST
    @Path("/{id}/attendance/checkin")
    fun checkIn(@PathParam("id") id: String, req: AttendanceRequest): Response {
        logger.info("Check-in request for employee ID {} at {} {}", id, req.date, req.time)

        val date = req.date
        val time = req.time

        if (date == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                .entity(mapOf("error" to "Date must be provided"))
                .build()
        }

        val error = dao.checkIn(id, date, time)
        return if (error != null) {
            logger.warn("Check-in failed for employee {}: {}", id, error)
            Response.status(Response.Status.BAD_REQUEST).entity(mapOf("error" to error)).build()
        } else {
            logger.info("Employee {} successfully checked in at {} {}", id, date, time)
            Response.status(Response.Status.OK).entity(mapOf("message" to "Checked in successfully")).build()
        }
    }

    @POST
    @Path("/{id}/attendance/checkout")
    fun checkOut(@PathParam("id") id: String, req: AttendanceRequest): Response {
        logger.info("Checkout request for employee ID {} at {} {}", id, req.date, req.time)

        val date = req.date
        val time = req.time

        if (date == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                .entity(mapOf("error" to "Date must be provided"))
                .build()
        }

        val error = dao.checkOut(id, date, time)
        return if (error != null) {
            logger.warn("Checkout failed for employee {}: {}", id, error)
            Response.status(Response.Status.BAD_REQUEST)
                .entity(mapOf("error" to error))
                .build()
        } else {
            logger.info("Employee {} successfully checked out at {} {}", id, date, time)
            Response.status(Response.Status.OK)
                .entity(mapOf("message" to "Checked out successfully"))
                .build()
        }
    }

    @GET
    @Path("/{id}/attendance")
    fun getAttendance(@PathParam("id") id: String): Response {
        logger.info("Fetching attendance records for employee ID {}", id)

        val records = dao.getAttendanceByEmployee(id)
        if (records.isEmpty()) {
            logger.warn("No attendance records found for employee {}", id)
            return Response.status(Response.Status.NOT_FOUND)
                .entity(mapOf("error" to "No attendance records found for employee $id"))
                .build()
        }

        return Response.status(Response.Status.OK).entity(records).build()
    }


    @GET
    @Path("/{employeeId}/attendance/summary")
    fun getAttendanceSummary(
        @PathParam("employeeId") employeeId: String,
        @QueryParam("from") startDateStr: String,
        @QueryParam("to") endDateStr: String
    ): Map<String, String> {
        val employee = dao.getById(employeeId) ?: return mapOf("error" to "Employee not found")

        val startDate = LocalDate.parse(startDateStr)
        val endDate = LocalDate.parse(endDateStr)

        val totalHours = dao.calculateTotalWorkingHours(employeeId, startDate, endDate)

        return mapOf(
            "employeeId" to employeeId,
            "name" to "${employee.firstName} ${employee.lastName}",
            "from" to startDate.toString(),
            "to" to endDate.toString(),
            "totalWorkingHours" to totalHours
        )
    }

}

data class EmployeeRequest(
    val firstName: String,
    val lastName: String,
    val role: Role,
    val department: Department
)

data class AttendanceRequest(
    val date: LocalDate?, // yyyy-MM-dd
    val time: LocalTime  // HH:mm
)
