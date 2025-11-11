using Front_Login.Models;
using Microsoft.AspNetCore.Mvc;

namespace Front_Login.Controllers
{
    public class CursosController : Controller
    {
        private readonly HttpClient _httpClient;

        public CursosController(IHttpClientFactory httpClientFactory)
        {
            _httpClient = httpClientFactory.CreateClient();
            _httpClient.BaseAddress = new Uri("http://localhost:8080/");  // Tu Spring Boot
        }

        public async Task<IActionResult> Index()
        {
            var response = await _httpClient.GetAsync("api/cursos");
            if (response.IsSuccessStatusCode)
            {
                var cursos = await response.Content.ReadFromJsonAsync<List<Curso>>();
                return View(cursos ?? new List<Curso>());
            }
            return View(new List<Curso>());
        }
    }
}

