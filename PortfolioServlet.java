import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class PortfolioServlet extends HttpServlet 
{

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException 
    {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>My Portfolio</title>");
        out.println("<style>");
        out.println("body { font-family: Arial; background: linear-gradient(to right, #74ebd5, #ACB6E5); margin:0; padding:0; }");
        out.println(".container { width: 80%; margin: auto; background: white; padding: 20px; border-radius: 10px; margin-top: 40px; box-shadow: 0 0 10px gray; }");
        out.println("h1 { text-align: center; color: #333; }");
        out.println("h3 { color: #444; border-bottom: 2px solid #eee; padding-bottom: 5px; }");
        out.println("ul { line-height: 1.8; }");
        out.println(".highlight { color: #007BFF; font-weight: bold; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body style='font-family:Arial;'>");
        out.println("<h1>Welcome to my Portfolio</h1>");
        out.println("<h3>Name - Pratyush Kumar Khamari</h3>");

        out.println("Course - MCA");
        out.println("<p><h3>About me :-</h3>");
        out.println("<ul>I like making fun,interactive things with code. I also talk and write about those things.</ul>");

        out.println("<h3>Education :</h3>");
        out.println("<ul><li>B.sc Computer Science in Centurion University</li>");
        out.println("<li>+2 Science in Vikash Higher Secondary School</li>");
        out.println("<li>Matriculation in SSVM</li></ul>");

        out.println("<h3>Skills :</h3>");
        out.println("<ul>");
		out.println("<li>Programming Languages : Python,Java,C++</li>");
        out.println("<li>Frontend : HTML,CSS,Javascript</li>");
        out.println("<li>Backend : MySQL</li>");
        out.println("</ul>");

        out.println("<h3>Projects :</h3>");
        out.println("<ul><li>Language Transalator using python</li></ul>");
        out.println("</p>");
        out.println("</body>");
        out.println("</html>");
    }
}