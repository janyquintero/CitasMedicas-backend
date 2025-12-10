package citasmedicas.dto;

import citasmedicas.entities.Consulta;
import java.util.List;

public class ConsultasResponse {
    private int count;
    private int pages;
    private List<Consulta> consultas;

    public ConsultasResponse(int count, int pages, List<Consulta> consultas) {
        this.count = count;
        this.pages = pages;
        this.consultas = consultas;
    }

    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }

    public int getPages() { return pages; }
    public void setPages(int pages) { this.pages = pages; }

    public List<Consulta> getConsultas() { return consultas; }
    public void setConsultas(List<Consulta> consultas) { this.consultas = consultas; }
}
