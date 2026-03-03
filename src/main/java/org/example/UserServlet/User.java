package UserServlet;




import Service.OtpService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java .io.IOException;

    @WebServlet("/sendOtp")
    public class User extends HttpServlet {

        private OtpService otpService = new OtpService();

        @Override
        protected void doPost(HttpServletRequest request,
                              HttpServletResponse response)
                throws ServletException, IOException {


            String mobile = request.getParameter("mobile");

            System.out.println("Received Mobile: " + mobile);

            otpService.sendOtp(mobile);


            response.getWriter().println("OTP Sent Successfully!");
        }
    }


