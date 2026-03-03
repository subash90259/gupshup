package DAO;





import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

    public class TemplateController extends HttpServlet {

        private TemplateService service = new TemplateService();

        @Override
        protected void doPost(HttpServletRequest request,
                              HttpServletResponse response)
                throws ServletException, IOException {

            String eventCode =
                    request.getParameter("eventCode");

            String channel =
                    request.getParameter("channel");

            String templateId =
                    request.getParameter("templateId");

            String templateType =
                    request.getParameter("templateType");

            service.addTemplate(
                    eventCode,
                    channel,
                    templateId,
                    templateType
            );

            response.getWriter().println("Template Saved Successfully!");
        }
    }

