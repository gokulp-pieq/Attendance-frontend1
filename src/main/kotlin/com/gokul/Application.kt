package com.gokul
import com.gokul.dao.AttendanceList
import com.gokul.dao.EmployeeList
import com.gokul.resource.AttendanceResource
import com.gokul.resource.EmployeeResource
import com.gokul.service.EmployeeManager
import io.dropwizard.Application
import io.dropwizard.setup.Environment
import java.util.EnumSet
import javax.servlet.DispatcherType
import javax.servlet.FilterRegistration

class Application : Application<AttendanceConfiguration>() {
    override fun run(configuration: AttendanceConfiguration, environment: Environment) {
        val employeeList= EmployeeList()
        val attendanceList= AttendanceList()
        val attendanceManager= EmployeeManager(employeeList,attendanceList)
        val attendanceResource = AttendanceResource(attendanceManager)
        val employeeResource= EmployeeResource(attendanceManager)
        environment.jersey().register(attendanceResource)
        environment.jersey().register(employeeResource)

        val cors: FilterRegistration.Dynamic = environment.servlets().addFilter("CORS", org.eclipse.jetty.servlets.CrossOriginFilter::class.java)

        cors.setInitParameter(org.eclipse.jetty.servlets.CrossOriginFilter.ALLOWED_ORIGINS_PARAM, "*")
        cors.setInitParameter(org.eclipse.jetty.servlets.CrossOriginFilter.ALLOWED_HEADERS_PARAM, "X-Requested-With,Content-Type,Accept,Origin,Authorization")
        cors.setInitParameter(org.eclipse.jetty.servlets.CrossOriginFilter.ALLOWED_METHODS_PARAM, "OPTIONS,GET,PUT,POST,DELETE,HEAD")
        cors.setInitParameter(org.eclipse.jetty.servlets.CrossOriginFilter.ALLOW_CREDENTIALS_PARAM, "true")

        cors.addMappingForUrlPatterns(EnumSet.allOf(DispatcherType::class.java), true, "/*")
    }
}
fun main(args: Array<String>) {
    Application().run(*args)
}