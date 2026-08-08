using Dapper;
using Microsoft.AspNetCore.Mvc;
using MySqlConnector;

namespace NutriFit.API.Controllers
{
    [ApiController]
    [Route("api/[controller]")]
    public class ThucDonController : ControllerBase
    {
        private readonly string _connectionString;

        public ThucDonController(IConfiguration configuration)
        {
            _connectionString = configuration.GetConnectionString("DefaultConnection")
                ?? throw new ArgumentNullException("Không tìm thấy chuỗi kết nối CSDL!");
        }

        [HttpPost("add")]
        public async Task<IActionResult> AddThucDon([FromBody] AddThucDonRequest request)
        {
            // Dòng log MỚI TINH để nhận diện xem C# đã chạy code mới chưa
            Console.WriteLine($"--> [THÊM VÀO NHẬT KÝ] User={request.IdNguoiDung}, Mon={request.TenMonAn}, Calo={request.Calo}");
            try
            {
                using var db = new MySqlConnection(_connectionString);
                await db.OpenAsync();

                var query = @"INSERT INTO NhatKyAnUong (id_nguoi_dung, ngay_an, bua_an, ten_mon_an, calo_thuc_te) 
                              VALUES (@IdNguoiDung, @Ngay, @BuaAn, @TenMonAn, @Calo)";
                
                var result = await db.ExecuteAsync(query, new
                {
                    IdNguoiDung = request.IdNguoiDung,
                    Ngay = request.Ngay,
                    BuaAn = request.BuaAn,
                    TenMonAn = request.TenMonAn,
                    Calo = request.Calo
                });

                if (result > 0) return Ok(new { success = true, message = "Lưu thực đơn thành công!" });
                return BadRequest(new { success = false, message = "Không thể lưu vào CSDL" });
            }
            catch (Exception ex)
            {
                Console.WriteLine("CRASH ADD THUC DON: " + ex.Message);
                return StatusCode(500, new { success = false, message = ex.Message });
            }
        }

        [HttpGet("get-by-date")]
        public async Task<IActionResult> GetThucDonByDate()
        {
            try
            {
                string? idParams = Request.Query["idNguoiDung"];
                string? ngayParams = Request.Query["ngay"];

                if (string.IsNullOrEmpty(idParams) || string.IsNullOrEmpty(ngayParams))
                    return BadRequest(new { success = false, message = "Thiếu tham số ID hoặc Ngày!" });

                int idNguoiDung = int.Parse(idParams);

                using var db = new MySqlConnection(_connectionString);
                
                var query = @"SELECT id AS idChiTiet, bua_an AS buaAn, ten_mon_an AS tenMonAn, calo_thuc_te AS calo
                              FROM NhatKyAnUong
                              WHERE id_nguoi_dung = @IdNguoiDung AND DATE(ngay_an) = @Ngay
                              ORDER BY id ASC";

                var list = await db.QueryAsync<ThucDonDto>(query, new { IdNguoiDung = idNguoiDung, Ngay = ngayParams });
                
                return Ok(new { success = true, data = list, total = list.Count() });
            }
            catch (Exception ex)
            {
                return StatusCode(500, new { success = false, message = "Lỗi Server: " + ex.Message });
            }
        }

        [HttpDelete("delete/{id}")]
        public async Task<IActionResult> DeleteThucDon(int id)
        {
            try
            {
                using var db = new MySqlConnection(_connectionString);
                var query = "DELETE FROM NhatKyAnUong WHERE id = @Id";
                var result = await db.ExecuteAsync(query, new { Id = id });

                if (result > 0) return Ok(new { success = true, message = "Đã xóa món ăn khỏi thực đơn!" });
                return BadRequest(new { success = false, message = "Không tìm thấy món ăn để xóa" });
            }
            catch (Exception ex)
            {
                return StatusCode(500, new { success = false, message = "Lỗi Server: " + ex.Message });
            }
        }
    }

    public class AddThucDonRequest
    {
        [System.Text.Json.Serialization.JsonPropertyName("idNguoiDung")] public int IdNguoiDung { get; set; }
        [System.Text.Json.Serialization.JsonPropertyName("ngay")] public string? Ngay { get; set; } 
        [System.Text.Json.Serialization.JsonPropertyName("tenMonAn")] public string? TenMonAn { get; set; }    
        [System.Text.Json.Serialization.JsonPropertyName("buaAn")] public string? BuaAn { get; set; }
        [System.Text.Json.Serialization.JsonPropertyName("calo")] public int Calo { get; set; }
    }

    public class ThucDonDto
    {
        [System.Text.Json.Serialization.JsonPropertyName("idChiTiet")] public int idChiTiet { get; set; }
        [System.Text.Json.Serialization.JsonPropertyName("buaAn")] public string? buaAn { get; set; }
        [System.Text.Json.Serialization.JsonPropertyName("tenMonAn")] public string? tenMonAn { get; set; }
        [System.Text.Json.Serialization.JsonPropertyName("calo")] public int calo { get; set; }
    }
}