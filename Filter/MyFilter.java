import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import java.io.*;

@WebFilter("/myServlet")
public class MyFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) {
        System.out.println("初始化MyFilter实例");
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws IOException, ServletException {
        PrintWriter pw = resp.getWriter();
        pw.println("Hello MyFilter");
        // 若需继续处理请求，需调用chain.doFilter(req, resp);
    }

    @Override
    public void destroy() {

        System.out.println("MyFilter实例被销毁");
    }
}