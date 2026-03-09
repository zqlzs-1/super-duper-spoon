package test03;

public class book {
    private int bno;
    private String bname;
    private String bAuthor;

    public int getBno() {
        return bno;
    }

    public void setBno(int bno) {
        this.bno = bno;
    }

    public String getbAuthor() {
        return bAuthor;
    }

    public void setbAuthor(String bAuthor) {
        this.bAuthor = bAuthor;
    }

    public String getBname() {
        return bname;
    }

    public void setBname(String bname) {
        this.bname = bname;
    }

    public book(String bname, int bno, String bAuthor) {
        this.bname = bname;
        this.bno = bno;
        this.bAuthor = bAuthor;
    }

    public book() {
    }
}

