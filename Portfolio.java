import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Portfolio extends HttpServlet {
    protected void doGet(HttpServletRequest req,
            HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>My Portfolio</title>");

        out.println("<style>");
        out.println("body{margin:0;font-family:Arial;background:#f4f4f4;}");
        out.println(".navbar{background:;blue:15px;text-align:center;}");
        out.println(".navbar a{color:white;margin:15px;text-decoration:none;font-weight:bold;}");
        out.println(".navbar a:hover{color:yellow;}");
        out.println(".hero{background:#ff6e40;color:white;text-align:center;padding:60px;}");
        out.println(".hero img{width:150px;height:150px;border-radius:50%;border:4px solid white;}");
        out.println(".section{padding:40px;text-align:center;}");
        out.println("h2{color:#1e3d59;}");
        out.println("table{width:80%;margin:auto;border-collapse:collapse;}");
        out.println("th,td{border:1px solid black;padding:10px;}");
        out.println("th{background:#1e3d59;color:white;}");
        out.println(".footer{background:blue;color:white;text-align:center;padding:15px;}");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='navbar'>");
        out.println("<a href='#home'>Home</a>");
        out.println("<a href='#about'>About</a>");
        out.println("<a href='#projects'>Projects</a>");
        out.println("<a href='#contact'>Contact</a>");
        out.println("</div>");
        out.println("<div class='hero' id='home'>");
        out.println("<img src='profile.jpg' alt='Profile'>");
        out.println("<h1>Sai Kavita Injiripu</h1>");
        out.println("<p>MCA Student | Java Developer</p>");
        out.println("</div>");
        out.println("<div class='section' id='about'>");
        out.println("<h2>About Me</h2>");
        out.println("<p>I am passionate about Java, Web Development and Cloud Computing.</p>");
        out.println("</div>");
        out.println("<div class='section' id='projects'>");
        out.println("<h2>My Projects</h2>");
        out.println("<table>");
        out.println("<tr><th>Project</th><th>Technology</th></tr>");
        out.println("<tr><td>Portfolio Website</td><td>Servlet, HTML, CSS</td></tr>");
        out.println("<tr><td>Student Management System</td><td>Java, JDBC</td></tr>");
        out.println("</table>");
        out.println("</div>");
        out.println("<div class='section' id='contact'>");
        out.println("<h2>Contact</h2>");
        out.println("<p>Email: saikavitainjiripu004@gmail.com</p>");
        out.println("</div>");
        out.println("<div class='footer'>");
        out.println("<p>© 2026 Sai Kavita Injiripu</p>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}