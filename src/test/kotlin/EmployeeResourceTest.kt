//import io.dropwizard.testing.junit.ResourceTestRule
//import org.junit.After
//import org.junit.Assert.assertEquals
//import org.junit.Before
//import org.junit.ClassRule
//import org.junit.Test
//import org.mockito.Mockito.*
//import javax.ws.rs.core.Response
//import java.time.LocalDate
//import java.time.LocalTime
//
//class EmployeeResourceTest {
//
//    companion object {
//        private val mockDao = mock(EmployeeDAO::class.java)
//
//        @JvmField
//        @ClassRule
//        val resources: ResourceTestRule = ResourceTestRule.builder()
//            .addResource(EmployeeResource(mockDao))
//            .build()
//    }
//
//    @Before
//    fun setUp() {
//        reset(mockDao) // Reset mocks before each test
//    }
//
//    @After
//    fun tearDown() {
//        reset(mockDao)
//    }
//
//    @Test
//    fun `test getAll returns list of employees`() {
//        val empList = listOf(
//            Employee("1", "John", Role.DEVELOPER, Role.DEVELOPER, Department.IT),
//            Employee("2", "Jane", "Smith", Role.MANAGER, Department.IT)
//        )
//        `when`(mockDao.getAll()).thenReturn(empList)
//
//        val response = resources.target("/employees")
//            .request()
//            .get(List::class.java)
//
//        assertEquals(2, response.size)
//        verify(mockDao).getAll()
//    }
//
//    @Test
//    fun `test addEmployee returns created status`() {
//        val req = EmployeeRequest("John", "Doe", Role.DEVELOPER, Department.IT)
//        val createdEmp = Employee("1", "John", "Doe", Role.DEVELOPER, Department.IT)
//        `when`(mockDao.add(any(Employee::class.java))).then { createdEmp }
//
//        val response = resources.target("/employees")
//            .request()
//            .post(javax.ws.rs.client.Entity.json(req))
//
//        assertEquals(Response.Status.CREATED.statusCode, response.status)
//        verify(mockDao).add(any(Employee::class.java))
//    }
//
//    @Test
//    fun `test checkIn success`() {
//        val req = AttendanceRequest(LocalDate.now().toString(), LocalTime.now().toString())
//        `when`(mockDao.checkIn(anyString(), any(LocalDate::class.java), any(LocalTime::class.java)))
//            .thenReturn(null) // no error
//
//        val response = resources.target("/employees/1/attendance/checkin")
//            .request()
//            .post(javax.ws.rs.client.Entity.json(req))
//
//        assertEquals(Response.Status.OK.statusCode, response.status)
//        verify(mockDao).checkIn(anyString(), any(LocalDate::class.java), any(LocalTime::class.java))
//    }
//
//    @Test
//    fun `test checkIn failure`() {
//        val req = AttendanceRequest(LocalDate.now().toString(), LocalTime.now().toString())
//        `when`(mockDao.checkIn(anyString(), any(LocalDate::class.java), any(LocalTime::class.java)))
//            .thenReturn("Already checked in")
//
//        val response = resources.target("/employees/1/attendance/checkin")
//            .request()
//            .post(javax.ws.rs.client.Entity.json(req))
//
//        assertEquals(Response.Status.BAD_REQUEST.statusCode, response.status)
//        verify(mockDao).checkIn(anyString(), any(LocalDate::class.java), any(LocalTime::class.java))
//    }
//
//    @Test
//    fun `test checkOut success`() {
//        val req = AttendanceRequest(LocalDate.now().toString(), LocalTime.now().toString())
//        `when`(mockDao.checkOut(anyString(), any(LocalDate::class.java), any(LocalTime::class.java)))
//            .thenReturn(null)
//
//        val response = resources.target("/employees/1/attendance/checkout")
//            .request()
//            .post(javax.ws.rs.client.Entity.json(req))
//
//        assertEquals(Response.Status.OK.statusCode, response.status)
//        verify(mockDao).checkOut(anyString(), any(LocalDate::class.java), any(LocalTime::class.java))
//    }
//
//    @Test
//    fun `test checkOut failure`() {
//        val req = AttendanceRequest(LocalDate.now().toString(), LocalTime.now().toString())
//        `when`(mockDao.checkOut(anyString(), any(LocalDate::class.java), any(LocalTime::class.java)))
//            .thenReturn("Not checked in yet")
//
//        val response = resources.target("/employees/1/attendance/checkout")
//            .request()
//            .post(javax.ws.rs.client.Entity.json(req))
//
//        assertEquals(Response.Status.BAD_REQUEST.statusCode, response.status)
//        verify(mockDao).checkOut(anyString(), any(LocalDate::class.java), any(LocalTime::class.java))
//    }
//}
