package domen;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;

public class Otpusna extends OpstiDomenskiObjekat {

    private Pacijent pacijent;
    private String uputnaDg;
    private String zavrsnaDg;
    private String prateceDg;

    private LocalDate lecenOd;
    private LocalDate lecenDo;

    private String operacija;
    private LocalDate datumOper;

    private String tekstOtpusne;

    private Lekar ordinirajuci;

    public Otpusna() {
    }

    public Otpusna(Pacijent pacijent, String uputnaDg, String zavrsnaDg,
            String prateceDg, LocalDate lecenOd, LocalDate lecenDo,
            String operacija, LocalDate datumOper, String tekstOtpusne,
            Lekar ordinirajuci) {

        this.pacijent = pacijent;
        this.uputnaDg = uputnaDg;
        this.zavrsnaDg = zavrsnaDg;
        this.prateceDg = prateceDg;
        this.lecenOd = lecenOd;
        this.lecenDo = lecenDo;
        this.operacija = operacija;
        this.datumOper = datumOper;
        this.tekstOtpusne = tekstOtpusne;
        this.ordinirajuci = ordinirajuci;
    }

    public Otpusna(Pacijent pac, Lekar ordinirajuci) {
        this.pacijent = pac;
        this.ordinirajuci = ordinirajuci;
    }

    public Pacijent getPacijent() {
        return pacijent;
    }

    public void setPacijent(Pacijent pacijent) {
        this.pacijent = pacijent;
    }

    public String getUputnaDg() {
        return uputnaDg;
    }

    public void setUputnaDg(String uputnaDg) {
        this.uputnaDg = uputnaDg;
    }

    public String getZavrsnaDg() {
        return zavrsnaDg;
    }

    public void setZavrsnaDg(String zavrsnaDg) {
        this.zavrsnaDg = zavrsnaDg;
    }

    public String getPrateceDg() {
        return prateceDg;
    }

    public void setPrateceDg(String prateceDg) {
        this.prateceDg = prateceDg;
    }

    public LocalDate getLecenOd() {
        return lecenOd;
    }

    public void setLecenOd(LocalDate lecenOd) {
        this.lecenOd = lecenOd;
    }

    public LocalDate getLecenDo() {
        return lecenDo;
    }

    public void setLecenDo(LocalDate lecenDo) {
        this.lecenDo = lecenDo;
    }

    public String getOperacija() {
        return operacija;
    }

    public void setOperacija(String operacija) {
        this.operacija = operacija;
    }

    public LocalDate getDatumOper() {
        return datumOper;
    }

    public void setDatumOper(LocalDate datumOper) {
        this.datumOper = datumOper;
    }

    public String getTekstOtpusne() {
        return tekstOtpusne;
    }

    public void setTekstOtpusne(String tekstOtpusne) {
        this.tekstOtpusne = tekstOtpusne;
    }

    public Lekar getOrdinirajuci() {
        return ordinirajuci;
    }

    public void setOrdinirajuci(Lekar ordinirajuci) {
        this.ordinirajuci = ordinirajuci;
    }

    @Override
    public String toString() {
        return pacijent.toString();
    }

    @Override
    public String nazivTabele() {
        return "otpusna";
    }

    @Override
    public String kraciNazivTabele() {
        return "o";
    }

    @Override
    public String joinDeo() {
        return "JOIN pacijent p ON o.sifraPac = p.sifraPac "
                + "JOIN lekar l ON o.sifraOrd = l.sifraLekara "
                + "LEFT JOIN specijalizacija sp ON l.sifraSpec = sp.sifraSpec "
                + "LEFT JOIN specijalizacija subsp ON l.sifraSubspec = subsp.sifraSpec";
    }

    @Override
    public String uslov() {
        return "";
    }

    @Override
    public String vrednostiUbacivanje() {
        return pacijent.getSifraPac()
                + ",'" + uputnaDg + "'"
                + ",'" + zavrsnaDg + "'"
                + ",'" + prateceDg + "'"
                + ",'" + lecenOd + "'"
                + ",'" + lecenDo + "'"
                + ",'" + operacija + "'"
                + ",'" + datumOper + "'"
                + ",'" + tekstOtpusne + "'"
                + "," + ordinirajuci.getSifraLekara();
    }

    @Override
    public String azuriranje() {
        return "uputnaDg='" + uputnaDg + "'"
                + ",zavrsnaDg='" + zavrsnaDg + "'"
                + ",prateceDg='" + prateceDg + "'"
                + ",lecenDo='" + lecenDo + "'"
                + ",operacija='" + operacija + "'"
                + ",datumOper='" + datumOper + "'"
                + ",tekstOtpusne='" + tekstOtpusne + "'"
                + ",sifraOrd=" + ordinirajuci.getSifraLekara()
                + " WHERE sifraPac=" + pacijent.getSifraPac()
                + " AND lecenOd='" + lecenOd + "'";
    }

    @Override
    public String brisanje() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String filter() {

        if (pacijent == null) {
            return "WHERE o.sifraOrd=" + ordinirajuci.getSifraLekara();
        }

        if (ordinirajuci == null || ordinirajuci.getImePrez() == null) {
            return "WHERE o.sifraPac=" + pacijent.getSifraPac();
        }

        return "WHERE o.sifraPac=" + pacijent.getSifraPac()
                + " AND o.sifraOrd=" + ordinirajuci.getSifraLekara();
    }

    @Override
    public List<OpstiDomenskiObjekat> vratiListuObj(ResultSet rs) {

        List<OpstiDomenskiObjekat> otps = new LinkedList<>();

        try {

            while (rs.next()) {

                Lekar le = new Lekar(
                        rs.getInt("sifraOrd"),
                        rs.getString("l.imePrez"),
                        new Specijalizacija(
                                rs.getInt("sp.sifraSpec"),
                                rs.getString("sp.nazivSpec")
                        ),
                        new Specijalizacija(
                                rs.getInt("subsp.sifraSpec"),
                                rs.getString("subsp.nazivSpec")
                        )
                );

                Pacijent p = new Pacijent(
                        rs.getInt("p.sifraPac"),
                        rs.getString("p.imePrez"),
                        rs.getDate("datumRodj").toLocalDate()
                );

                Otpusna o = new Otpusna(
                        p,
                        rs.getString("uputnaDg"),
                        rs.getString("zavrsnaDg"),
                        rs.getString("prateceDg"),
                        rs.getDate("lecenOd").toLocalDate(),
                        rs.getDate("lecenDo").toLocalDate(),
                        rs.getString("operacija"),
                        rs.getDate("datumOper").toLocalDate(),
                        rs.getString("tekstOtpusne"),
                        le
                );

                otps.add(o);
            }

        } catch (SQLException ex) {
            System.out.println(ex);
        }

        return otps;
    }
}