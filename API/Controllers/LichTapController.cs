using Dapper;
using Microsoft.AspNetCore.Mvc;
using MySqlConnector;

namespace NutriFit.API.Controllers
{
    [ApiController]
    [Route("api/[controller]")]
    public class LichTapController : ControllerBase
    {
        private readonly string _connectionString;

        public LichTapController(IConfiguration configuration)
        {
            _connectionString = configuration.GetConnectionString("DefaultConnection")
                ?? throw new ArgumentNullException("Không tìm thấy chuỗi kết nối CSDL!");
        }

        [HttpPost("add")]
        public async Task<IActionResult> AddLichTap([FromBody] AddLichTapRequest request)
        {
            Console.WriteLine($"--> NHẬN ĐƯỢC ADD: User={request.IdNguoiDung}, Ngay={request.NgayTap}, BaiTap={request.IdBaiTap}");
            try
            {
                using var db = new MySqlConnection(_connectionString);
                await db.OpenAsync();

                var checkQuery = "SELECT id FROM LichTap WHERE id_nguoi_dung = @IdNguoiDung AND ngay_tap = @NgayTap";
                var idLichTap = await db.QueryFirstOrDefaultAsync<int?>(checkQuery, new { IdNguoiDung = request.IdNguoiDung, NgayTap = request.NgayTap });

                if (idLichTap == null || idLichTap == 0)
                {
                    var insertLichQuery = @"INSERT INTO LichTap (id_nguoi_dung, ngay_tap, ghi_chu) 
                                            VALUES (@IdNguoiDung, @NgayTap, @GhiChu);
                                            SELECT LAST_INSERT_ID();";
                    idLichTap = await db.ExecuteScalarAsync<int>(insertLichQuery, request);
                }

                var insertChiTietQuery = "INSERT INTO ChiTietLichTap (id_lich_tap, id_bai_tap, gio_tap) VALUES (@IdLichTap, @IdBaiTap, @GioTap)";
                var result = await db.ExecuteAsync(insertChiTietQuery, new
                {
                    IdLichTap = idLichTap,
                    IdBaiTap = request.IdBaiTap,
                    GioTap = request.GioTap
                });

                if (result > 0) return Ok(new { success = true, message = "Thêm bài tập thành công!" });
                return BadRequest(new { success = false, message = "Lỗi khi lưu chi tiết bài tập" });
            }
            catch (Exception ex)
            {
                return StatusCode(500, new { success = false, message = ex.Message });
            }
        }

        [HttpGet("get-by-date")]
        public async Task<IActionResult> GetLichTapByDate()
        {
            try
            {
                string idParams = Request.Query["idNguoiDung"].ToString();
                if (string.IsNullOrEmpty(idParams)) idParams = Request.Query["id_nguoi_dung"].ToString();
                
                string ngayParams = Request.Query["ngay"].ToString();
                if (string.IsNullOrEmpty(ngayParams)) ngayParams = Request.Query["ngay_tap"].ToString();

                int idNguoiDung = int.Parse(idParams);
                using var db = new MySqlConnection(_connectionString);

                var query = @"SELECT ct.id AS IdChiTiet, 
                                     ct.gio_tap AS GioTap, 
                                     b.ten_bai_tap AS TenBaiTap, 
                                     b.mo_ta AS MoTa
                              FROM ChiTietLichTap ct
                              INNER JOIN LichTap l ON ct.id_lich_tap = l.id
                              INNER JOIN BaiTap b ON ct.id_bai_tap = b.id
                              WHERE l.id_nguoi_dung = @IdNguoiDung AND l.ngay_tap = @NgayTap
                              ORDER BY ct.gio_tap ASC";

                var list = await db.QueryAsync<LichTapDto>(query, new { IdNguoiDung = idNguoiDung, NgayTap = ngayParams });
                return Ok(new { success = true, data = list, total = list.Count() });
            }
            catch (Exception ex)
            {
                return StatusCode(500, new { success = false, message = "Lỗi Server: " + ex.Message });
            }
        }

        [HttpDelete("delete/{id}")]
        public async Task<IActionResult> DeleteChiTietLichTap(int id)
        {
            try
            {
                using var db = new MySqlConnection(_connectionString);
                var query = "DELETE FROM ChiTietLichTap WHERE id = @Id";
                var result = await db.ExecuteAsync(query, new { Id = id });

                if (result > 0) return Ok(new { success = true, message = "Đã xóa bài tập khỏi lịch!" });
                return BadRequest(new { success = false, message = "Không tìm thấy bài tập để xóa" });
            }
            catch (Exception ex)
            {
                return StatusCode(500, new { success = false, message = "Lỗi Server: " + ex.Message });
            }
        }
    }

    public class AddLichTapRequest
    {
        [System.Text.Json.Serialization.JsonPropertyName("idNguoiDung")]
        public int IdNguoiDung { get; set; }
        [System.Text.Json.Serialization.JsonPropertyName("ngayTap")]
        public string? NgayTap { get; set; } 
        [System.Text.Json.Serialization.JsonPropertyName("idBaiTap")]
        public int IdBaiTap { get; set; }    
        [System.Text.Json.Serialization.JsonPropertyName("gioTap")]
        public string? GioTap { get; set; }  
        [System.Text.Json.Serialization.JsonPropertyName("ghiChu")]
        public string? GhiChu { get; set; } = "";
    }

    public class LichTapDto
    {
        [System.Text.Json.Serialization.JsonPropertyName("idChiTiet")]
        public int IdChiTiet { get; set; }
        [System.Text.Json.Serialization.JsonPropertyName("gioTap")]
        public string? GioTap { get; set; }
        [System.Text.Json.Serialization.JsonPropertyName("tenBaiTap")]
        public string? TenBaiTap { get; set; }
        [System.Text.Json.Serialization.JsonPropertyName("moTa")]
        public string? MoTa { get; set; }
    }
}