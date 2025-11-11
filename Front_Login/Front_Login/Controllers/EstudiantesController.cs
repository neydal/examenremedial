using Microsoft.AspNetCore.Mvc;
using Front_Login.Models; // Ajusta el namespace si es diferente
using System.Net.Http.Json;
using System.Collections.Generic;
using System.Threading.Tasks;

namespace Front_Login.Controllers
{
    public class EstudiantesController : Controller
    {
        private readonly HttpClient _httpClient;

        // Inyección de IHttpClientFactory para consumir la API Spring Boot
        public EstudiantesController(IHttpClientFactory httpClientFactory)
        {
            _httpClient = httpClientFactory.CreateClient();
            _httpClient.BaseAddress = new Uri("http://localhost:8080/"); // Tu API Spring Boot
        }

        // GET: /Estudiantes
        public async Task<IActionResult> Index()
        {
            try
            {
                var response = await _httpClient.GetAsync("api/estudiantes");
                if (response.IsSuccessStatusCode)
                {
                    var estudiantes = await response.Content.ReadFromJsonAsync<List<Estudiante>>();
                    return View(estudiantes ?? new List<Estudiante>());
                }
                else
                {
                    // En caso de error, mostrar lista vacía
                    ViewBag.Error = "No se pudieron cargar los estudiantes.";
                    return View(new List<Estudiante>());
                }
            }
            catch (HttpRequestException)
            {
                ViewBag.Error = "Error de conexión con el servidor. Verifica que Spring Boot esté corriendo en puerto 8080.";
                return View(new List<Estudiante>());
            }
        }
    }
}