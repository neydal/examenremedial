namespace Front_Login.Models
{
    public class Estudiante
    {
        public int IdEstudiante { get; set; }
        public string NombreEstudiante { get; set; } = string.Empty;
        public string EmailEstudiante { get; set; } = string.Empty;
        public int EdadEstudiante { get; set; }
        public string EstadoEstudiante { get; set; } = "ACTIVO";
    }
}
