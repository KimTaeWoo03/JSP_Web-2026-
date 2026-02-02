package board;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/BoardRewriteProcCon.do")
public class BoardRewriteProcCon extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
		request.setCharacterEncoding("utf-8");

		// ============ 원글 정보 (답글 위치 계산용) ============
		int num = Integer.parseInt(request.getParameter("num"));
		int ref = Integer.parseInt(request.getParameter("ref"));
		int re_step = Integer.parseInt(request.getParameter("re_step"));
		int re_level = Integer.parseInt(request.getParameter("re_level"));
		
		//=============== 새 답글 데이터 ================
		String Writer = request.getParameter("Writer");
		String Subject = request.getParameter("Subject");
		String Email = request.getParameter("Email");
		String Password = request.getParameter("Password");
		String Content = request.getParameter("Content");
		
		// DTO에 데이터 담기
		BoardDTO bean = new BoardDTO();
		bean.setWriter(Writer);
		bean.setSubject(Subject);
		bean.setEmail(Email);
		bean.setPassword(Password);
		bean.setContent(Content);
		
		 // ============= DAO 호출하여 답글 저장 ================
		BoardDAO bdao = new BoardDAO();
		bdao.insertReply(bean, ref,re_step, re_level);	// 오라클에 댓글 저장
		
		//===================== PRG 패턴 : 리다이렉트 ==============
		response.sendRedirect("BoardListCon.do");
	
	
	}

}






