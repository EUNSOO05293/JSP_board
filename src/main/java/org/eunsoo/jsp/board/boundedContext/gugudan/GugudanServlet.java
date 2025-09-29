package org.eunsoo.jsp.board.boundedContext.gugudan;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/gugudan")
public class GugudanServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8"); // UTF-8 출력
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html; charset=UTF-8");

        var out = resp.getWriter(); //공부용이라 var 사용

        // 2단부터 9단까지 출력문
        for (int dan = 2; dan <= 9; dan++) {
            out.append("<h3>== 구구단 " + dan + "단 ==</h3>\n");
            for (int i = 1; i <= 9; i++) {
                out.append(dan + " * " + i + " = " + (dan * i) + "<br>\n");
            }
            out.append("<br>\n");
        }
    }
}
