namespace Front_Login.Models
{
    public class Curso
    {
        public int IdCurso { get; set; }
        public string NombreCurso { get; set; } = string.Empty;
        public string DescripcionCurso { get; set; } = string.Empty;
        public string EstadoCurso { get; set; } = "ACTIVO";
    }
}
