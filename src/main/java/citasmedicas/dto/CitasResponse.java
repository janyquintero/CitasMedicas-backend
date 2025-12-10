package citasmedicas.dto;

import citasmedicas.entities.Cita;
import java.util.List;

public class CitasResponse {
    private int count;
    private int pages;
    private List<Cita> citas;

    public CitasResponse(int count, int pages, List<Cita> citas) {
        this.count = count;
        this.pages = pages;
        this.citas = citas;
    }

    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }

    public int getPages() { return pages; }
    public void setPages(int pages) { this.pages = pages; }

    public List<Cita> getCitas() { return citas; }
    public void setCitas(List<Cita> citas) { this.citas = citas; }
}
