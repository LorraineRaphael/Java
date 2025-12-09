package model;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.itheima.model.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/user")
public class UserServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // 1. 获取请求中的JSON数据
        StringBuilder sb = new StringBuilder();
        String line;
        BufferedReader reader = req.getReader();
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }

        // 2. 将JSON转换为User对象并输出
        ObjectMapper objectMapper = new ObjectMapper();
        User u = objectMapper.readValue(sb.toString(), User.class);
        System.out.println("JSON格式的数据转换为User对象：\n" + u);

        // 3. 设置响应类型为JSON
        resp.setContentType("application/json;charset=UTF-8");

        // 4. 创建User对象并转换为JSON响应
        User user = new User("lisi", 18, "女");
        String userJson = objectMapper.writeValueAsString(user);
        PrintWriter writer = resp.getWriter();
        writer.println(userJson);
    }
}