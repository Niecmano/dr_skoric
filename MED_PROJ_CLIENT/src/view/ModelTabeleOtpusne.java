package view;

import domen.Otpusna;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author QQ287UT
 */
public class ModelTabeleOtpusne extends AbstractTableModel {

    private List<Otpusna> otpusne;

    private String[] kols = {
        "lekar",
        "datum",
        "pacijent"
    };

    public ModelTabeleOtpusne(List<Otpusna> izvestaji) {
        this.otpusne = izvestaji;
    }

    @Override
    public int getRowCount() {
        return otpusne.size();
    }

    @Override
    public int getColumnCount() {
        return kols.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {

        Otpusna ot = otpusne.get(rowIndex);

        switch (columnIndex) {

            case 0:
                return ot.getOrdinirajuci();

            case 1:
                DateTimeFormatter f =
                        DateTimeFormatter.ofPattern("dd.MM.yyyy");

                return ot.getLecenOd().format(f);

            case 2:
                return ot.getPacijent().getImePrez();

            default:
                throw new AssertionError();
        }
    }

    public Otpusna getIzvestaj(int red) {
        return otpusne.get(red);
    }

    @Override
    public String getColumnName(int column) {
        return kols[column];
    }
}