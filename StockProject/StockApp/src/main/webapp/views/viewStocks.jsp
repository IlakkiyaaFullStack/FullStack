<%@page language="java" %>
<html>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@6.0.0-alpha.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-MKn5NWVBEuQXJE7TSKSgPUmMiSCmVTfCsR+VSSeQpHnoyJQZZFn/kBn+Ht5jZDPQ" crossorigin="anonymous">
<link rel="stylesheet" type="text/css" href="style.css">
<script type="module" src="https://cdn.jsdelivr.net/npm/bootstrap@6.0.0-alpha.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-+PW0IDVGGwmpaBQvcXY+W0BcpHpITFB3dSfSoGvDdHtLbrLpSbpGcvtQRM/BJpz+" crossorigin="anonymous"></script>
<title>
Stock viewings
</title>
<body>
<ul class="nav nav-tabs">
  <li class="nav-item">
    <a class="nav-link active" aria-current="page" href="#">Home</a>
  </li>
  <li class="nav-item">
    <a class="nav-link" href="#">Holdings</a>
  </li>
  <li class="nav-item">
    <a class="nav-link" href="#">Buy</a>
  </li>
</ul>
<p>Select your option to proceed</p>
<div class="container" style="margin-top:18px">
  <div class="grid">
    <div class="g-col-6">
    <button class="btn-solid btn-styled theme-primary">View Holdings</button></div>
    <div class="g-col-6"><button class="btn-solid btn-styled theme-primary">Buy Stocks</button></div>
  </div>

</div>

</body>
</html>