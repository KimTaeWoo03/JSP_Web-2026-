package board;

public class BoardDTO {
	int Num;
    String Writer;
    String Email;
    String Subject;
    String Password;
    String Reg_date;
    int Ref;     
    int Re_step; // 댓글의 번호를 추출하기 위한 글순서 숫자가 클수록 아래로 표시)
    int Re_level; // 0=원글 1=답글 2=답글의 답글
    int Readcount;
    String Content;
	public int getNum() {
		return Num;
	}
	public void setNum(int num) {
		Num = num;
	}
	public String getWriter() {
		return Writer;
	}
	public void setWriter(String writer) {
		Writer = writer;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}
	public String getSubject() {
		return Subject;
	}
	public void setSubject(String subject) {
		Subject = subject;
	}
	public String getPassword() {
		return Password;
	}
	public void setPassword(String password) {
		Password = password;
	}
	public String getReg_date() {
		return Reg_date;
	}
	public void setReg_date(String reg_date) {
		Reg_date = reg_date;
	}
	public int getRef() {
		return Ref;
	}
	public void setRef(int ref) {
		Ref = ref;
	}
	public int getRe_step() {
		return Re_step;
	}
	public void setRe_step(int re_step) {
		Re_step = re_step;
	}
	public int getRe_level() {
		return Re_level;
	}
	public void setRe_level(int re_level) {
		Re_level = re_level;
	}
	public int getReadcount() {
		return Readcount;
	}
	public void setReadcount(int readcount) {
		Readcount = readcount;
	}
	public String getContent() {
		return Content;
	}
	public void setContent(String content) {
		Content = content;
	}
    
    
    
}
