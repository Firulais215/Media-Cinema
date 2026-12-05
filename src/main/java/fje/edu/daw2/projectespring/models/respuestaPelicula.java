package fje.edu.daw2.projectespring.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class respuestaPelicula {
    @JsonProperty("Search")
    private List<Pelicula> Search;

    @JsonProperty("totalResults")
    private String totalResults;

    @JsonProperty("Response")
    private String Response;

    public List<Pelicula> getSearch() {
        return Search;
    }

    public void setSearch(List<Pelicula> search) {
        this.Search = search;
    }

    public String getTotalResults() {
        return totalResults;
    }

    public void setTotalResults(String totalResults) {
        this.totalResults = totalResults;
    }

    public String getResponse() {
        return Response;
    }

    public void setResponse(String response) {
        this.Response = response;
    }
}
