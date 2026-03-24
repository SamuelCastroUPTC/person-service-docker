package co.edu.uptc.personservice.dto;

/**
 * DTO genérico para envolver todas las respuestas de la API con información del servidor.
 * Permite demostrar qué nodo/IP respondió a cada petición en un ambiente distribuido.
 */
public class ApiResponse<T> {
    private String serverIp;
    private T data;

    public ApiResponse() {
    }

    public ApiResponse(String serverIp, T data) {
        this.serverIp = serverIp;
        this.data = data;
    }

    public String getServerIp() {
        return serverIp;
    }

    public void setServerIp(String serverIp) {
        this.serverIp = serverIp;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
