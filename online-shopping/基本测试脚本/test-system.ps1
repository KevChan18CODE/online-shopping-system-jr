# save as test-system.ps1
$urls = @(
    "首页",        "http://localhost:8080/",
    "用户注册",    "http://localhost:8080/user/register",
    "用户登录",    "http://localhost:8080/user/login",
    "个人中心",    "http://localhost:8080/user/profile",
    "商品浏览",    "http://localhost:8080/products",
    "购物车",      "http://localhost:8080/cart",
    "H2数据库",    "http://localhost:8080/h2-console"
)

Write-Host "=== 在线购物系统健康检查 ===" -ForegroundColor Cyan

for ($i = 0; $i -lt $urls.Count; $i += 2) {
    $name = $urls[$i]
    $url = $urls[$i+1]
    
    Write-Host "$name: " -NoNewline
    try {
        $req = [System.Net.HttpWebRequest]::Create($url)
        $req.Method = "HEAD"
        $req.Timeout = 2000
        $resp = $req.GetResponse()
        
        if ([int]$resp.StatusCode -eq 200) {
            Write-Host "✅" -ForegroundColor Green -NoNewline
        } else {
            Write-Host "⚠️ ($([int]$resp.StatusCode))" -ForegroundColor Yellow -NoNewline
        }
        $resp.Close()
    } catch {
        Write-Host "❌" -ForegroundColor Red -NoNewline
    }
    Write-Host " $url"
}