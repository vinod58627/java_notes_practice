package org.example.OopsConcepts;

public class AccessModifiers {

    private String prName;

    public String pbName;

    protected String prtName;

    public AccessModifiers(String prName, String pbName, String prtName) {
        this.prName = prName;
        this.pbName = pbName;
        this.prtName = prtName;
    }

    public String getPrName() {
        return prName;
    }

    public void setPrName(String prName) {
        this.prName = prName;
    }

    public String getPbName() {
        return pbName;
    }

    public void setPbName(String pbName) {
        this.pbName = pbName;
    }

    public String getPrtName() {
        return prtName;
    }

    public void setPrtName(String prtName) {
        this.prtName = prtName;
    }

    @Override
    public String toString() {
        return "AccessModifiers{" +
                "prName='" + prName + '\'' +
                ", pbName='" + pbName + '\'' +
                ", prtName='" + prtName + '\'' +
                '}';
    }
}
