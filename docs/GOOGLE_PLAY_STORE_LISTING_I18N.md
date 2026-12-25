# Google Play Store Multi-Language Listing (12 Locales, ASO v3)

> 对应 `app/src/main/res/xml/locales_config.xml` 支持的全部 8 种语言：`en-US`、`zh-CN`、`ja-JP`、`ko-KR`、`de-DE`、`es-ES`、`fr-FR`、`pt-BR`。
> 全部 8 个语种均已通过 `google-play-aso` `validate-copy` 字符上限校验（Title ≤ 30、Short Description ≤ 80、Full Description ≤ 4000），并对齐 `v1.5.4` 真实源码能力（本地离线播放、无云端账号、Android 8+ 本地热点、双区布局 `MAIN_WITH_SIDEBAR`、周排期与离线备份、多屏 LAN 分组协同、可选 Home/Kiosk 主屏、7 天试用与订阅/买断授权说明）。
> 提示：非母语译文在正式上传 Play Console 前仍建议进行母语与法务复核。

---

## 1. English (en-US) — Default

- **Title (29/30)**:
  `LocalSignage: Digital Signage`
- **Short Description (79/80)**:
  `Offline digital signage, kiosk & menu board for Android. LAN control, no cloud.`
- **Full Description (3909/4000)**: 详见 [`docs/GOOGLE_PLAY_STORE_LISTING_EN.md`](GOOGLE_PLAY_STORE_LISTING_EN.md)

---

## 2. 简体中文 (zh-CN)

- **Title (23/30)**:
  `LocalSignage：离线广告机与数字标牌`
- **Short Description (51/80)**:
  `安卓平板与商用屏离线数字标牌、电子餐牌与 Kiosk 播放器。支持排期与局域网多屏管理，无需云端账号。`
- **Full Description (1548/4000)**:
```text
将安卓平板、商用展示屏或兼容媒体盒变成稳定可靠的本地优先数字标牌播放器、Kiosk 展示终端与动态电子餐牌。

LocalSignage 专为餐饮门店、咖啡馆、零售商超、酒店、诊所与企业大堂打造，所有本地素材直接存于设备中运行，无需注册云账号，不上传商家素材至公网服务器，减少断网黑屏风险。

核心优势（本地优先与离线播放）
• 纯本地离线播放：图片、高清/4K 视频（视设备硬件解码能力）、HTML5 离线包与播放列表保存在设备本地，无外网也能流畅播放。
• 无云端账号依赖：无需注册与登录外部平台，门店与企业素材严格留在局域网内。
• 本地热点兜底：现场无 Wi-Fi 路由器时，支持 Android 8+ 设备开启本地热点直接连接并更新内容。

三步快速上手（免装电脑客户端）
1. 在展示设备上打开 LocalSignage，屏幕显示二维码、局域网地址与 6 位一次性配对码。
2. 同一 Wi-Fi 下，用手机、平板或电脑浏览器扫码或输入局域网地址即可进入控制台。
3. 上传素材、编排场景、播放列表或排期并点击播放，关闭浏览器后大屏仍独立持续运行。

全格式多媒体、双区模板与排期备份
• 图片轮播：支持 JPG、PNG、WebP、GIF、BMP、AVIF，支持停留时长、适配/裁剪模式、模糊背景（Android 12+）及淡入、滑动、缩放转场。
• 视频循环：基于 Media3 硬件加速播放 MP4、WebM、MKV、MOV，支持独立音量、静音与倍速控制。
• 滚动字幕与叠加层：支持全屏公告与跑马灯字幕，自定义字体、字号、前景/背景色与滚动速度。
• 全屏与双区布局：支持全屏及主画面+侧边栏（Main + Sidebar）模板，同时展示主视觉与辅助信息。
• HTML5 与网页看板：支持本地 HTML5/ZIP 离线包及 HTTPS 内网网页定时刷新。
• 局域网直播流：支持局域网或 HTTPS 的 HLS（.m3u8）、MPEG-DASH（.mpd）与 RTSP 流。
• 排期与离线备份：基于 Resource → Scene → Playlist 结构，支持按星期与时段排期、横竖屏切换及离线项目导出/导入。

局域网多屏分组与协同管理
通过 NSD/mDNS 及 UDP 广播自动发现并配对局域网内多台展示屏。支持设备分组、实时状态监控、一键同步内容或为单屏分配专属播放列表。

24/7 商用级稳定保活
内置前台媒体播放服务、可选默认主屏（Home/Kiosk 启动器模式）、开机自恢复（视 Android 版本与厂商策略）、屏幕常亮、全屏沉浸、操作日志与单资源失败重试/跳过/兜底机制。

试用、Pro 订阅与永久买断说明
• 7 天完整试用：首次启动即享全部功能 7 天体验，无需绑定支付方式。
• 试用后基础模式：试用期满后既有内容继续播放，不影响展示；新增内容限制为基础图片/视频播放（最多 10 个素材、1 个基础轮播）。
• 可选 Pro 升级：通过 Google Play 月度/年度订阅或一次性永久买断，解锁不限素材、高级内容、排期与多屏协同。
• 授权与离线说明：付费权益绑定您的 Google 账号，可在兼容 Google Play 设备恢复。订阅需周期性连接 Google Play 校验（最长 7 天离线宽限）；长期断网部署推荐选择永久买断。

常见问题
问：没有互联网能播放吗？
答：可以。本地图片、视频、HTML5 包、播放列表与排期均直接从设备本地存储离线播放。

问：需要安装电脑软件或注册云账号吗？
答：不需要。同一局域网内任意浏览器即可完成上传与管理。

立即使用 LocalSignage，部署私密、可靠的本地离线数字标牌。
```

---

## 3. 日本語 (ja-JP)

- **Title (24/30)**:
  `LocalSignage: オフラインサイネージ`
- **Short Description (51/80)**:
  `Android向けオフラインデジタルサイネージ・電子メニュー・キオスク再生。クラウド不要でLAN操作。`
- **Full Description (1638/4000)**:
```text
Androidタブレット、業務用ディスプレイ、対応メディアボックスを、ローカルファーストのデジタルサイネージ・キオスク端末・電子メニューボードに変えるプレーヤーアプリです。

飲食店、カフェ、小売店、ホテル、クリニック、オフィス受付向けに設計され、クラウドアカウント不要・外部アップロード不要で端末内ストレージから安定再生します。

LocalSignageが選ばれる理由
• ローカルオフライン再生：画像、HD/4K動画（端末性能依存）、HTML5パッケージ、プレイリストを端末内に保存し、インターネットなしで再生。
• クラウド・アカウント不要：会員登録や外部サーバー送信なしで、店舗・企業データをLAN内に保持。
• ローカルホットスポット対応：Wi-Fiルーターがない場所でも、対応Android 8+端末からローカルホットスポットを起動して接続・更新可能。

3ステップで簡単導入（PC専用ソフト不要）
1. 表示端末でLocalSignageを開き、QRコード・ローカルIP・6桁ペアリングコードを表示。
2. 同じWi-Fi内のスマホ・タブレット・PCブラウザから接続。
3. 素材アップロードやプレイリスト・スケジュールを設定して再生。ブラウザを閉じても再生を継続します。

多彩なコンテンツ・2分割レイアウト・スケジュール
• 画像スライドショー：JPG/PNG/WebP/GIF/BMP/AVIF対応。表示時間、フィット/クロップ、ぼかし背景（Android 12+）、フェード/スライド/ズーム切替。
• 動画ループ：Media3によるMP4/WebM/MKV/MOV再生、音量・ミュート・再生速度制御。
• スクロールテキスト＆オーバーレイ：フォント・色・速度を設定できる全画面テキストやテロップ。
• 全画面＆2分割レイアウト：メイン＋サイドバー構成で動画やポスターと案内情報を同時表示。
• HTML5＆Webダッシュボード：ローカルHTML5/ZIPパッケージやHTTPS社内Webページの自動更新表示。
• ローカルライブ配信：HLS（.m3u8）、MPEG-DASH（.mpd）、RTSPストリーム再生。
• 週間スケジュール＆オフラインバックアップ：曜日・時間帯スケジュール、縦横切替、プロジェクトのエクスポート/インポート対応。

マルチスクリーンLAN管理
NSD/mDNSとUDP探索で同一LAN内の複数端末を検出・ペアリング。グループ分け、稼働監視、一括配信、端末別プレイリスト割当に対応。

24/7商用安定運用
フォアグラウンド再生サービス、ホーム/キオスクランチャーモード（任意）、起動時自動再開（Android/メーカー仕様に依存）、スリープ防止、全画面表示、操作ログ、エラー時の自動リトライ/スキップ/フォールバックを備えています。

トライアル・Proプラン・買い切りライセンス
• 7日間フル機能トライアル：初回起動から7日間、支払い登録なしで全機能をお試しいただけます。
• 終了後の基本モード：既存コンテンツはそのまま再生継続。新規追加は基本の画像/動画（最大10素材・基本プレイリスト1件）に制限されます。
• Proアップグレード（任意）：Google Playの月額/年額サブスクリプションまたは買い切り（Lifetime）で全機能を解放。
• ライセンス規定：購入はGoogleアカウントに紐付き対応端末で復元可能。サブスクリプションは定期的なGoogle Play認証が必要（オフライン猶予最大7日）。長期オフライン運用には買い切りを推奨します。

FAQ
Q: インターネットなしでも再生できますか？
A: はい。端末内に保存されたメディアやスケジュールはオフラインで再生されます。

Q: PCソフトやクラウドアカウントは必要ですか？
A: 不要です。同じWi-Fi内の標準ブラウザから操作できます。
```

---

## 4. 한국어 (ko-KR)

- **Title (27/30)**:
  `LocalSignage: 오프라인 디지털 사이니지`
- **Short Description (61/80)**:
  `Android용 오프라인 디지털 사이니지·키오스크·전자 메뉴판 플레이어. 클라우드 없이 LAN 브라우저 제어.`
- **Full Description (1846/4000)**:
```text
Android 태블릿, 상업용 디스플레이, 호환 미디어 박스를 안정적인 로컬 우선(Local-First) 디지털 사이니지 플레이어, 키오스크 디스플레이, 전자 메뉴판으로 전환하세요.

음식점, 카페, 매장, 호텔, 병원, 기업 로비를 위해 설계되어 클라우드 계정이나 외부 업로드 없이 기기 로컬 저장소에서 끊김 없이 재생합니다.

왜 LocalSignage인가요?
• 진정한 로컬 오프라인 재생: 이미지, HD/4K 동영상(기기 디코딩 성능 의존), HTML5 패키지, 재생목록을 로컬에 저장해 인터넷 없이 재생.
• 클라우드·계정 불필요: 회원가입 없이 매장 콘텐츠를 로컬 네트워크 내부에만 안전하게 보관.
• 로컬 핫스팟 지원: Wi-Fi 공유기가 없는 현장에서도 Android 8+ 지원 기기에서 로컬 핫스팟을 열어 연결 및 업데이트 가능.

3단계 간편 설정 (PC 소프트웨어 불필요)
1. 디스플레이 기기에서 LocalSignage를 열어 QR 코드, 로컬 IP, 6자리 페어링 코드를 확인합니다.
2. 같은 Wi-Fi의 스마트폰·태블릿·PC 브라우저에서 접속합니다.
3. 미디어를 업로드하고 씬·재생목록·스케줄을 설정한 뒤 재생하면 브라우저를 닫아도 계속 실행됩니다.

다양한 미디어·2분할 레이아웃·스케줄
• 이미지 슬라이드쇼: JPG/PNG/WebP/GIF/BMP/AVIF 지원, 재생 시간, 맞춤/자르기, 블러 배경(Android 12+), 페이드/슬라이드/줌 전환.
• 동영상 루프: Media3 기반 MP4/WebM/MKV/MOV 하드웨어 가속 재생, 볼륨·음소거·배속 제어.
• 스크롤 텍스트 및 오버레이: 글꼴·색상·속도를 지정하는 전체 화면 공지 및 티커 자막.
• 전체 화면 및 2분할 템플릿: 메인 + 사이드바 레이아웃으로 영상·포스터와 보조 정보를 함께 표시.
• HTML5 및 웹 대시보드: 로컬 HTML5/ZIP 패키지 및 HTTPS 사내 웹페이지 자동 새로고침 지원.
• 로컬 라이브 스트림: HLS(.m3u8), MPEG-DASH(.mpd), RTSP 스트림 재생.
• 주간 스케줄 및 오프라인 백업: 요일/시간대별 예약 재생, 가로/세로 전환, 프로젝트 내보내기/가져오기.

멀티 스크린 LAN 통합 관리
NSD/mDNS 및 UDP 폴백으로 로컬 네트워크의 여러 화면을 검색·페어링하고, 그룹 관리, 실시간 상태 모니터링, 일괄 배포 또는 화면별 재생목록 지정이 가능합니다.

24/7 상업용 안정성
포그라운드 재생 서비스, 선택적 홈/키오스크 런처 모드, 부팅 시 자동 재개(Android/제조사 정책에 따라 다름), 화면 켜짐 유지, 전체 화면 몰입 모드, 작업 로그 및 자동 재시도/건너뛰기/폴백 복구 기능을 제공합니다.

체험판·Pro 구독·영구 라이선스 안내
• 7일 전체 기능 체험: 첫 실행 후 결제 수단 등록 없이 7일간 모든 기능을 체험할 수 있습니다.
• 체험 종료 후 기본 모드: 기존 콘텐츠는 계속 재생되며, 신규 추가는 기본 이미지/동영상(최대 10개 미디어, 기본 재생목록 1개)으로 제한됩니다.
• 선택적 Pro 업그레이드: Google Play 월간/연간 구독 또는 1회성 영구(Lifetime) 구매로 모든 기능을 잠금 해제합니다.
• 라이선스 정책: 구매 내역은 Google 계정에 귀속되며 호환 기기에서 복원 가능합니다. 구독은 주기적 Google Play 확인이 필요하며(오프라인 유예 최대 7일), 장기 오프라인 운영에는 영구 구매를 권장합니다.

자주 묻는 질문
Q: 인터넷 없이 재생할 수 있나요?
A: 네. 로컬 미디어, 재생목록, 스케줄은 기기 저장소에서 오프라인으로 재생됩니다.

Q: PC 프로그램이나 클라우드 계정이 필요한가요?
A: 아니요. 같은 Wi-Fi의 일반 웹 브라우저에서 모두 관리할 수 있습니다.
```

---

## 5. Deutsch (de-DE)

- **Title (29/30)**:
  `LocalSignage: Digital Signage`
- **Short Description (76/80)**:
  `Offline Digital Signage, Kiosk & Menüboard für Android. Per LAN, ohne Cloud.`
- **Full Description (3421/4000)**:
```text
Verwandeln Sie Android-Tablets, kommerzielle Displays und kompatible Media-Boxen in einen zuverlässigen, lokalen Digital-Signage-Player, Kiosk-Bildschirm und ein dynamisches Menüboard.

Entwickelt für Restaurants, Cafés, Einzelhandel, Hotels, Praxen und Büros: Inhalte laufen direkt aus dem lokalen Speicher – ohne Cloud-Konto, ohne Medien-Uploads in die Cloud und ohne schwarze Bildschirme bei Internetausfall.

WARUM LOCALSIGNAGE (LOCAL-FIRST & OFFLINE)
• Lokale Offline-Wiedergabe: Bilder, HD/4K-Videos (geräteabhängig), HTML5-Pakete und Playlists bleiben auf dem Gerät und laufen ohne Internet.
• Kein Cloud-Konto nötig: Keine Registrierung, keine Cloud-Uploads – Ihre Inhalte bleiben im lokalen Netzwerk.
• Lokaler Hotspot-Fallback: Kein WLAN-Router vor Ort? Starten Sie auf unterstützten Android-8+-Geräten einen lokalen Hotspot zum Verbinden und Aktualisieren.

IN 3 SCHRITTEN STARTKLAR (OHNE PC-SOFTWARE)
1. Öffnen Sie LocalSignage auf dem Display für QR-Code, lokale IP und 6-stelligen Kopplungscode.
2. Scannen Sie den QR-Code oder öffnen Sie die lokale Adresse im Browser von Smartphone, Tablet oder PC im selben WLAN.
3. Medien hochladen, Szenen, Playlists oder Zeitpläne anlegen und starten – danach kann der Browser geschlossen werden.

FORMATE, DUAL-ZONE-LAYOUTS & ZEITPLÄNE
• Bild-Diashows: JPG, PNG, WebP, GIF, BMP, AVIF mit Anzeigedauer, Anpassung/Zuschnitt, Blur-Hintergrund (Android 12+) sowie Fade-, Slide- und Zoom-Übergängen.
• Videoschleifen: Hardwarebeschleunigte MP4-, WebM-, MKV- und MOV-Wiedergabe via Media3 mit Lautstärke, Stummschaltung und Geschwindigkeit.
• Lauftexte & Overlays: Vollbild-Hinweise und Ticker-Banner mit eigenen Schriftarten, Farben und Geschwindigkeiten.
• Vollbild & Dual-Zone-Layout: Nutzen Sie Vollbild oder das Main-+Sidebar-Template für Hauptinhalte und Zusatzinfos.
• HTML5 & Web-Dashboards: Lokale HTML5/ZIP-Pakete oder HTTPS-Intranetseiten mit optionaler Auto-Aktualisierung.
• Lokale Livestreams: HLS (.m3u8), MPEG-DASH (.mpd) und RTSP.
• Zeitpläne & Offline-Backup: Wöchentliche Zeitpläne, Hoch-/Querformat sowie Offline-Export/-Import von Projekten.

MULTI-SCREEN-LAN-VERWALTUNG
Mehrere Displays im LAN per NSD/mDNS oder UDP-Fallback erkennen und koppeln. Bildschirme gruppieren, Live-Status überwachen, Updates verteilen oder eigene Playlists pro Display zuweisen.

24/7-DAUERBETRIEB
Vordergrund-Wiedergabedienst, optionaler Home-/Kiosk-Launcher-Modus, Autostart (abhängig von Android-/Herstellerrichtlinien), Dauer-Aktiv-Modus, Vollbild, Betriebsprotokolle und automatische Retry-/Skip-/Fallback-Fehlerbehandlung.

TESTPHASE, PRO-ABO & LIFETIME-LIZENZ
• 7-Tage-Volltest: Alle Funktionen ab erstem Start ohne Zahlungsdaten testen.
• Basis-Modus danach: Bestehende Inhalte laufen weiter; neue Uploads sind auf Basis-Bilder/-Videos begrenzt (bis 10 Medien, 1 Basis-Playlist).
• Optionales Pro-Upgrade: Monatliches/jährliches Google-Play-Abo oder einmaliger Lifetime-Kauf.
• Lizenzbedingungen: Käufe sind an Ihr Google-Konto gebunden und auf kompatiblen Geräten wiederherstellbar. Abos erfordern regelmäßige Play-Prüfung (bis 7 Tage Offline-Kulanz); für dauerhaften Offline-Betrieb wird Lifetime empfohlen.

FAQ
F: Funktioniert die Wiedergabe ohne Internet?
A: Ja. Lokale Medien, Playlists und Zeitpläne laufen offline direkt vom Gerätespeicher.

F: Brauche ich PC-Software oder ein Cloud-Konto?
A: Nein. Die Steuerung erfolgt komplett im Browser im selben WLAN.
```

---

## 6. Español (es-ES)

- **Title (29/30)**:
  `LocalSignage: Digital Signage`
- **Short Description (75/80)**:
  `Señalización digital offline, kiosco y menú Android. Control LAN, sin nube.`
- **Full Description (3637/4000)**:
```text
Convierte tablets Android, pantallas comerciales y reproductores compatibles en un sistema fiable y local-first de señalización digital, pantalla kiosco y tablero de menú digital con LocalSignage.

Diseñado para restaurantes, cafeterías, tiendas, hoteles, clínicas y oficinas, reproduce desde almacenamiento local sin cuentas en la nube ni pantallas negras por cortes de internet.

POR QUÉ ELEGIR LOCALSIGNAGE (LOCAL-FIRST Y OFFLINE)
• Reproducción local real: Imágenes, vídeos HD/4K (según hardware del dispositivo), paquetes HTML5 y listas se guardan y reproducen sin internet.
• Sin cuenta ni nube: Cero registros y cero subidas externas; tu contenido comercial permanece en tu red local.
• Punto de acceso local de respaldo: ¿Sin router Wi-Fi? En dispositivos Android 8+ compatibles, activa un hotspot local para conectar y actualizar pantallas.

CONFIGURACIÓN EN 3 PASOS (SIN SOFTWARE DE PC)
1. Abre LocalSignage en la pantalla para ver el código QR, la IP local y el código de vinculación de 6 dígitos.
2. Escanea el QR o abre la dirección local en el navegador de tu móvil, tablet o PC en el mismo Wi-Fi.
3. Sube archivos, crea escenas, listas o horarios y pulsa Reproducir; puedes cerrar el navegador mientras la pantalla sigue activa.

MULTIFORMATO, DISEÑO DOBLE ZONA Y HORARIOS
• Presentaciones de imágenes: JPG, PNG, WebP, GIF, BMP y AVIF con duración, ajuste/recorte, fondo desenfocado (Android 12+) y transiciones (fade, slide, zoom).
• Vídeos en bucle: MP4, WebM, MKV y MOV con aceleración por hardware vía Media3, volumen, silencio y velocidad.
• Textos desplazables y superposiciones: Avisos a pantalla completa y tickers con fuentes, colores y velocidad configurables.
• Pantalla completa y doble zona: Plantilla Principal + Barra lateral (Main + Sidebar) para combinar vídeo o póster con información lateral.
• HTML5 y paneles web: Paquetes locales HTML5/ZIP o páginas HTTPS de intranet con recarga automática opcional.
• Transmisiones locales: HLS (.m3u8), MPEG-DASH (.mpd) y RTSP.
• Horarios y copia de seguridad offline: Programación semanal por franjas, orientación vertical/horizontal y exportación/importación offline de proyectos.

GESTIÓN MULTIPANTALLA EN LAN
Descubre y vincula varias pantallas en tu red local mediante NSD/mDNS o respaldo UDP. Organiza grupos de dispositivos, supervisa el estado en vivo y asigna listas por pantalla.

FIABILIDAD COMERCIAL 24/7
Servicio en primer plano, modo lanzador Home/Kiosco opcional, reinicio automático al arrancar (sujeto a políticas de Android/fabricante), pantalla siempre activa, modo inmersivo, registros de operación y recuperación automática ante errores.

PRUEBA, SUSCRIPCIÓN PRO Y LICENCIA VITALICIA
• Prueba completa de 7 días: Evalúa todas las funciones desde el primer inicio sin tarjeta.
• Modo básico posterior: El contenido existente sigue reproduciéndose; los nuevos elementos se limitan a reproducción básica de imagen/vídeo (hasta 10 archivos y 1 lista básica).
• Mejora Pro opcional: Desbloquea todas las funciones mediante suscripción mensual/anual en Google Play o compra única vitalicia (Lifetime).
• Términos de licencia: Las compras se vinculan a tu cuenta de Google y se restauran en dispositivos compatibles. Las suscripciones requieren verificación periódica con Google Play (hasta 7 días de margen offline); para uso offline prolongado se recomienda Lifetime.

PREGUNTAS FRECUENTES
P: ¿Funciona la reproducción sin internet?
R: Sí. Los archivos locales, listas y horarios se reproducen offline desde el dispositivo.

P: ¿Necesito software de PC o cuenta en la nube?
R: No. Todo se gestiona desde cualquier navegador en el mismo Wi-Fi local.
```

---

## 7. Français (fr-FR)

- **Title (29/30)**:
  `LocalSignage: Digital Signage`
- **Short Description (80/80)**:
  `Affichage dynamique hors ligne, borne et menu Android. Contrôle LAN, sans cloud.`
- **Full Description (3500/4000)**:
```text
Transformez vos tablettes Android, écrans commerciaux et boîtiers compatibles en lecteur d'affichage dynamique (digital signage), borne kiosque et tableau de menu numérique local-first avec LocalSignage.

Conçu pour restaurants, cafés, commerces, hôtels, cliniques et halls d'entreprise, LocalSignage diffuse depuis le stockage local sans compte cloud ni écran noir en cas de coupure internet.

POURQUOI CHOISIR LOCALSIGNAGE (LOCAL-FIRST & HORS LIGNE)
• Lecture locale fiable : Images, vidéos HD/4K (selon le matériel), packages HTML5 et playlists restent sur l'appareil et tournent sans internet.
• Sans compte ni cloud : Aucune inscription ni envoi vers un serveur externe ; vos contenus restent sur votre réseau local.
• Point d'accès local de secours : Pas de routeur Wi-Fi ? Démarrez un hotspot local sur les appareils Android 8+ compatibles pour mettre à jour l'écran.

MISE EN PLACE EN 3 ÉTAPES (SANS LOGICIEL PC)
1. Ouvrez LocalSignage sur l'écran pour afficher le QR code, l'IP locale et le code d'appairage à 6 chiffres.
2. Scannez le QR code ou ouvrez l'adresse locale depuis le navigateur d'un téléphone, tablette ou PC sur le même Wi-Fi.
3. Importez vos médias, créez scènes, playlists ou plannings et lancez la lecture ; fermez ensuite le navigateur.

MULTIFORMAT, DOUBLE ZONE & PLANIFICATION
• Diaporamas d'images : JPG, PNG, WebP, GIF, BMP, AVIF avec durée, recadrage, fond flouté (Android 12+) et transitions (fondu, glissement, zoom).
• Boucles vidéo : Lecture MP4, WebM, MKV, MOV accélérée via Media3 avec volume, muet et vitesse.
• Textes défilants et bandeaux : Annonces plein écran et tickers avec polices, couleurs et vitesse réglables.
• Plein écran et double zone : Modèle Principal + Barre latérale (Main + Sidebar) pour associer visuels et informations.
• HTML5 et tableaux de bord web : Packages HTML5/ZIP locaux ou pages intranet HTTPS avec actualisation automatique.
• Flux en direct locaux : HLS (.m3u8), MPEG-DASH (.mpd) et RTSP.
• Plannings et sauvegarde hors ligne : Programmation hebdomadaire, orientation portrait/paysage et export/import hors ligne de projets.

GESTION MULTI-ÉCRANS EN LAN
Détectez et associez plusieurs écrans sur votre réseau local via NSD/mDNS ou secours UDP. Créez des groupes, suivez l'état en direct et attribuez des playlists par écran.

FIABILITÉ COMMERCIALE 24/7
Service de lecture au premier plan, mode lanceur Accueil/Kiosque en option, reprise au démarrage (selon Android et le fabricant), écran maintenu allumé, mode immersif, journaux et reprise automatique sur erreur.

ESSAI, ABONNEMENT PRO & LICENCE À VIE
• Essai complet de 7 jours : Testez toutes les fonctions dès le premier lancement sans carte bancaire.
• Mode de base ensuite : Le contenu existant continue de jouer ; les ajouts sont limités à la lecture image/vidéo de base (10 médias max et 1 playlist simple).
• Mise à niveau Pro en option : Abonnement mensuel/annuel Google Play ou achat unique à vie (Lifetime).
• Conditions de licence : Les achats sont liés à votre compte Google et restaurables sur les appareils compatibles. Les abonnements nécessitent une vérification périodique Google Play (jusqu'à 7 jours de grâce hors ligne) ; la licence à vie est recommandée pour un usage hors ligne prolongé.

FAQ
Q : La lecture fonctionne-t-elle sans internet ?
R : Oui. Médias locaux, playlists et plannings fonctionnent hors ligne depuis l'appareil.

Q : Faut-il un logiciel PC ou un compte cloud ?
R : Non. Tout se gère depuis un navigateur web sur le même Wi-Fi local.
```

---

## 8. Português (pt-BR)

- **Title (29/30)**:
  `LocalSignage: Digital Signage`
- **Short Description (77/80)**:
  `Sinalização digital offline, quiosque e cardápio Android. Via LAN, sem nuvem.`
- **Full Description (3447/4000)**:
```text
Transforme tablets Android, telas comerciais e boxes compatíveis em um player confiável e local-first de sinalização digital, display quiosque e cardápio digital com o LocalSignage.

Feito para restaurantes, cafeterias, lojas, hotéis, clínicas e recepções, reproduz direto do armazenamento local sem conta na nuvem e sem tela preta quando a internet cai.

POR QUE ESCOLHER O LOCALSIGNAGE (LOCAL-FIRST E OFFLINE)
• Reprodução local de verdade: Imagens, vídeos HD/4K (conforme hardware do aparelho), pacotes HTML5 e playlists ficam no dispositivo e rodam sem internet.
• Sem conta e sem nuvem: Sem cadastro e sem envio de mídia para servidores externos; seu conteúdo fica na rede local.
• Hotspot local de reserva: Sem roteador Wi-Fi no local? Ative um hotspot local em aparelhos Android 8+ compatíveis para conectar e atualizar telas.

CONFIGURAÇÃO EM 3 PASSOS (SEM PROGRAMA NO PC)
1. Abra o LocalSignage na tela para ver o QR code, o IP local e o código de pareamento de 6 dígitos.
2. Escaneie o QR code ou abra o endereço local no navegador de qualquer celular, tablet ou PC no mesmo Wi-Fi.
3. Envie mídias, monte cenas, playlists ou agendamentos e clique em Reproduzir; depois pode fechar o navegador.

MULTIFORMATO, LAYOUT DUPLA ZONA E AGENDAMENTO
• Slideshows de imagens: JPG, PNG, WebP, GIF, BMP e AVIF com duração, ajuste/corte, fundo desfocado (Android 12+) e transições (fade, slide, zoom).
• Vídeos em loop: MP4, WebM, MKV e MOV com aceleração via Media3, controle de volume, mudo e velocidade.
• Textos rolantes e sobreposições: Avisos em tela cheia e tickers com fontes, cores e velocidade configuráveis.
• Tela cheia e dupla zona: Modelo Principal + Barra lateral (Main + Sidebar) para exibir vídeo ou cartaz com informações extras.
• HTML5 e painéis web: Pacotes locais HTML5/ZIP ou páginas HTTPS da intranet com atualização automática opcional.
• Transmissões locais: HLS (.m3u8), MPEG-DASH (.mpd) e RTSP.
• Agendamento e backup offline: Programação semanal por horário, modo retrato/paisagem e exportação/importação offline de projetos.

GESTÃO MULTITELAS EM REDE LOCAL (LAN)
Descubra e pareie várias telas na rede local via NSD/mDNS ou fallback UDP. Organize grupos de dispositivos, acompanhe o status ao vivo e defina playlists por tela.

CONFIABILIDADE COMERCIAL 24/7
Serviço em primeiro plano, modo launcher Início/Quiosque opcional, retomada ao ligar (sujeita às políticas do Android/fabricante), tela sempre ativa, tela cheia imersiva, logs de operação e recuperação automática de erros.

TESTE, ASSINATURA PRO E LICENÇA VITALÍCIA
• Teste completo de 7 dias: Avalie todos os recursos no primeiro uso sem cadastrar cartão.
• Modo básico após o teste: O conteúdo existente continua rodando; novos envios ficam limitados ao básico de imagem/vídeo (até 10 mídias e 1 playlist básica).
• Upgrade Pro opcional: Desbloqueie tudo com assinatura mensal/anual no Google Play ou compra única vitalícia (Lifetime).
• Termos de licença: Compras ficam vinculadas à sua conta Google e podem ser restauradas em aparelhos compatíveis. Assinaturas exigem verificação periódica no Google Play (até 7 dias de tolerância offline); para uso offline prolongado recomendamos a licença vitalícia.

PERGUNTAS FREQUENTES
P: A reprodução funciona sem internet?
R: Sim. Mídias locais, playlists e agendamentos rodam offline direto do aparelho.

P: Preciso de software no PC ou conta na nuvem?
R: Não. Tudo é controlado pelo navegador no mesmo Wi-Fi local.
```

---

## 9. Español (Latinoamérica / es-419)

- **Title (29/30)**:
  `LocalSignage: Digital Signage`
- **Short Description (75/80)**:
  `Señalización digital offline, kiosco y menú Android. Control LAN, sin nube.`
- **Full Description (3569/4000)**:
```text
Convierte tablets Android, pantallas comerciales y dispositivos compatibles en un reproductor confiable y local-first de señalización digital, pantalla kiosco y menú digital con LocalSignage.

Ideal para restaurantes, cafeterías, tiendas, hoteles, clínicas y oficinas, reproduce desde almacenamiento local sin cuentas en la nube ni pantallas negras cuando falla internet.

POR QUÉ ELEGIR LOCALSIGNAGE (LOCAL-FIRST Y OFFLINE)
• Reproducción local real: Imágenes, videos HD/4K (según hardware del equipo), paquetes HTML5 y listas se guardan y reproducen sin internet.
• Sin cuenta ni nube: Cero registros y cero subidas externas; tu contenido comercial permanece en tu red local.
• Hotspot local de respaldo: ¿Sin router Wi-Fi? En dispositivos Android 8+ compatibles, activa un hotspot local para conectar y actualizar pantallas.

CONFIGURACIÓN EN 3 PASOS (SIN SOFTWARE DE PC)
1. Abre LocalSignage en la pantalla para ver el código QR, la IP local y el código de vinculación de 6 dígitos.
2. Escanea el QR o abre la dirección local en el navegador de tu celular, tablet o PC en el mismo Wi-Fi.
3. Sube archivos, crea escenas, listas u horarios y pulsa Reproducir; luego puedes cerrar el navegador.

MULTIFORMATO, DISEÑO DOBLE ZONA Y HORARIOS
• Presentaciones de imágenes: JPG, PNG, WebP, GIF, BMP y AVIF con duración, ajuste/recorte, fondo desenfocado (Android 12+) y transiciones (fade, slide, zoom).
• Videos en bucle: MP4, WebM, MKV y MOV con aceleración por hardware vía Media3, volumen, silencio y velocidad.
• Textos desplazables y banners: Avisos en pantalla completa y tickers con fuentes, colores y velocidad configurables.
• Pantalla completa y doble zona: Plantilla Principal + Barra lateral (Main + Sidebar) para combinar video o póster con información lateral.
• HTML5 y paneles web: Paquetes locales HTML5/ZIP o páginas HTTPS de intranet con recarga automática opcional.
• Transmisiones locales: HLS (.m3u8), MPEG-DASH (.mpd) y RTSP.
• Horarios y respaldo offline: Programación semanal por franjas, orientación vertical/horizontal y exportación/importación offline de proyectos.

GESTIÓN MULTIPANTALLA EN LAN
Descubre y vincula varias pantallas en tu red local mediante NSD/mDNS o respaldo UDP. Organiza grupos de dispositivos, monitorea el estado en vivo y asigna listas por pantalla.

CONFIABILIDAD COMERCIAL 24/7
Servicio en primer plano, modo lanzador Home/Kiosco opcional, reinicio automático al encender (sujeto a políticas de Android/fabricante), pantalla siempre activa, modo inmersivo, registros de operación y recuperación automática ante errores.

PRUEBA, SUSCRIPCIÓN PRO Y LICENCIA VITALICIA
• Prueba completa de 7 días: Evalúa todas las funciones desde el primer inicio sin tarjeta.
• Modo básico posterior: El contenido existente sigue reproduciéndose; los nuevos elementos se limitan a reproducción básica de imagen/video (hasta 10 archivos y 1 lista básica).
• Mejora Pro opcional: Desbloquea todas las funciones mediante suscripción mensual/anual en Google Play o compra única vitalicia (Lifetime).
• Términos de licencia: Las compras se vinculan a tu cuenta de Google y se restauran en equipos compatibles. Las suscripciones requieren verificación periódica con Google Play (hasta 7 días de margen offline); para uso offline prolongado recomendamos Lifetime.

PREGUNTAS FRECUENTES
P: ¿Funciona la reproducción sin internet?
R: Sí. Los archivos locales, listas y horarios se reproducen offline desde el dispositivo.

P: ¿Necesito software de PC o cuenta en la nube?
R: No. Todo se gestiona desde cualquier navegador en el mismo Wi-Fi local.
```


---

## 10. Español (Estados Unidos / es-US)

- **Title (29/30)**:
  `LocalSignage: Digital Signage`
- **Short Description (75/80)**:
  `Señalización digital offline, kiosco y menú Android. Control LAN, sin nube.`
- **Full Description (3569/4000)**:
```text
Convierte tablets Android, pantallas comerciales y dispositivos compatibles en un reproductor confiable y local-first de señalización digital, pantalla kiosco y menú digital con LocalSignage.

Ideal para restaurantes, cafeterías, tiendas, hoteles, clínicas y oficinas, reproduce desde almacenamiento local sin cuentas en la nube ni pantallas negras cuando falla internet.

POR QUÉ ELEGIR LOCALSIGNAGE (LOCAL-FIRST Y OFFLINE)
• Reproducción local real: Imágenes, videos HD/4K (según hardware del equipo), paquetes HTML5 y listas se guardan y reproducen sin internet.
• Sin cuenta ni nube: Cero registros y cero subidas externas; tu contenido comercial permanece en tu red local.
• Hotspot local de respaldo: ¿Sin router Wi-Fi? En dispositivos Android 8+ compatibles, activa un hotspot local para conectar y actualizar pantallas.

CONFIGURACIÓN EN 3 PASOS (SIN SOFTWARE DE PC)
1. Abre LocalSignage en la pantalla para ver el código QR, la IP local y el código de vinculación de 6 dígitos.
2. Escanea el QR o abre la dirección local en el navegador de tu celular, tablet o PC en el mismo Wi-Fi.
3. Sube archivos, crea escenas, listas u horarios y pulsa Reproducir; luego puedes cerrar el navegador.

MULTIFORMATO, DISEÑO DOBLE ZONA Y HORARIOS
• Presentaciones de imágenes: JPG, PNG, WebP, GIF, BMP y AVIF con duración, ajuste/recorte, fondo desenfocado (Android 12+) y transiciones (fade, slide, zoom).
• Videos en bucle: MP4, WebM, MKV y MOV con aceleración por hardware vía Media3, volumen, silencio y velocidad.
• Textos desplazables y banners: Avisos en pantalla completa y tickers con fuentes, colores y velocidad configurables.
• Pantalla completa y doble zona: Plantilla Principal + Barra lateral (Main + Sidebar) para combinar video o póster con información lateral.
• HTML5 y paneles web: Paquetes locales HTML5/ZIP o páginas HTTPS de intranet con recarga automática opcional.
• Transmisiones locales: HLS (.m3u8), MPEG-DASH (.mpd) y RTSP.
• Horarios y respaldo offline: Programación semanal por franjas, orientación vertical/horizontal y exportación/importación offline de proyectos.

GESTIÓN MULTIPANTALLA EN LAN
Descubre y vincula varias pantallas en tu red local mediante NSD/mDNS o respaldo UDP. Organiza grupos de dispositivos, monitorea el estado en vivo y asigna listas por pantalla.

CONFIABILIDAD COMERCIAL 24/7
Servicio en primer plano, modo lanzador Home/Kiosco opcional, reinicio automático al encender (sujeto a políticas de Android/fabricante), pantalla siempre activa, modo inmersivo, registros de operación y recuperación automática ante errores.

PRUEBA, SUSCRIPCIÓN PRO Y LICENCIA VITALICIA
• Prueba completa de 7 días: Evalúa todas las funciones desde el primer inicio sin tarjeta.
• Modo básico posterior: El contenido existente sigue reproduciéndose; los nuevos elementos se limitan a reproducción básica de imagen/video (hasta 10 archivos y 1 lista básica).
• Mejora Pro opcional: Desbloquea todas las funciones mediante suscripción mensual/anual en Google Play o compra única vitalicia (Lifetime).
• Términos de licencia: Las compras se vinculan a tu cuenta de Google y se restauran en equipos compatibles. Las suscripciones requieren verificación periódica con Google Play (hasta 7 días de margen offline); para uso offline prolongado recomendamos Lifetime.

PREGUNTAS FRECUENTES
P: ¿Funciona la reproducción sin internet?
R: Sí. Los archivos locales, listas y horarios se reproducen offline desde el dispositivo.

P: ¿Necesito software de PC o cuenta en la nube?
R: No. Todo se gestiona desde cualquier navegador en el mismo Wi-Fi local.
```


---

## 11. Русский (ru-RU)

- **Title (29/30)**:
  `LocalSignage: Digital Signage`
- **Short Description (80/80)**:
  `Офлайн плеер digital signage, киоск и меню-борд для Android. По LAN, без облака.`
- **Full Description (3403/4000)**:
```text
Превратите планшеты Android, коммерческие экраны и совместимые медиаприставки в надежный локальный плеер Digital Signage, киоск и цифровое меню-борд с LocalSignage.

Создано для ресторанов, кафе, магазинов, отелей, клиник и офисов: контент воспроизводится из локальной памяти без облачных аккаунтов и черных экранов при обрыве интернета.

ПОЧЕМУ LOCALSIGNAGE (LOCAL-FIRST И ОФЛАЙН)
• Настоящее офлайн-воспроизведение: Изображения, HD/4K видео (зависит от устройства), HTML5-пакеты и плейлисты хранятся на устройстве и работают без интернета.
• Без облака и аккаунтов: Никакой регистрации и загрузки медиа в облако — контент остается в вашей локальной сети.
• Локальная точка доступа: Нет Wi-Fi роутера? На совместимых устройствах Android 8+ запустите локальную точку доступа для подключения и обновления экрана.

НАСТРОЙКА ЗА 3 ШАГА (БЕЗ ПРОГРАММ НА ПК)
1. Откройте LocalSignage на экране — появятся QR-код, локальный IP и 6-значный код сопряжения.
2. Отсканируйте QR-код или откройте локальный адрес в браузере телефона, планшета или ПК в той же сети Wi-Fi.
3. Загрузите медиа, создайте сцены, плейлисты или расписание и нажмите «Воспроизвести» — браузер можно закрыть.

ФОРМАТЫ, ДВУХЗОННЫЙ МАКЕТ И РАСПИСАНИЕ
• Слайд-шоу: JPG, PNG, WebP, GIF, BMP, AVIF с длительностью, режимами масштабирования, размытием фона (Android 12+) и переходами (fade, slide, zoom).
• Видео по кругу: Аппаратное воспроизведение MP4, WebM, MKV, MOV через Media3 с громкостью, отключением звука и скоростью.
• Бегущая строка и оверлеи: Полноэкранные объявления и тикеры с настройкой шрифта, цвета и скорости.
• Полный экран и две зоны: Шаблон «Основной экран + боковая панель» (Main + Sidebar) для совместного показа видео и доп. информации.
• HTML5 и веб-дашборды: Локальные HTML5/ZIP пакеты и HTTPS-страницы интрасети с автообновлением.
• Локальные трансляции: Потоки HLS (.m3u8), MPEG-DASH (.mpd) и RTSP.
• Расписание и бэкап: Еженедельное расписание по времени, портретная/альбомная ориентация и офлайн экспорт/импорт проектов.

УПРАВЛЕНИЕ НЕСКОЛЬКИМИ ЭКРАНАМИ ПО LAN
Обнаруживайте и подключайте экраны в локальной сети через NSD/mDNS или UDP. Объединяйте устройства в группы, следите за статусом и назначайте отдельные плейлисты.

КОММЕРЧЕСКАЯ НАДЕЖНОСТЬ 24/7
Служба переднего плана, опциональный режим Home/Kiosk лаунчера, автозапуск после перезагрузки (зависит от политики Android/производителя), запрет сна, полноэкранный режим, журналы и автовосстановление при ошибках.

ПРОБНЫЙ ПЕРИОД, PRO-ПОДПИСКА И ПОЖИЗНЕННАЯ ЛИЦЕНЗИЯ
• 7 дней полного доступа: Тестируйте все функции сразу после первого запуска без привязки карты.
• Базовый режим после триала: Существующий контент продолжает воспроизводиться; новые загрузки ограничены базовым показом фото/видео (до 10 файлов и 1 базовый плейлист).
• Опциональный Pro: Разблокируйте все функции через месячную/годовую подписку Google Play или разовую покупку Lifetime.
• Условия лицензии: Покупки привязаны к аккаунту Google и восстанавливаются на совместимых устройствах. Подписке нужна периодическая проверка Google Play (офлайн-льгота до 7 дней); для долгой автономной работы рекомендуем Lifetime.

ЧАСТЫЕ ВОПРОСЫ
В: Работает ли воспроизведение без интернета?
О: Да. Локальные медиа, плейлисты и расписание работают офлайн прямо с устройства.

В: Нужна ли программа на ПК или облачный аккаунт?
О: Нет. Всё управление идет через обычный браузер в той же локальной сети Wi-Fi.
```


---

## 12. Bahasa Indonesia (id)

- **Title (29/30)**:
  `LocalSignage: Digital Signage`
- **Short Description (79/80)**:
  `Pemutar digital signage offline, kios & menu board Android. Kontrol LAN, lokal.`
- **Full Description (3356/4000)**:
```text
Ubah tablet Android, layar komersial, dan media box yang kompatibel menjadi pemutar digital signage lokal, layar kios, dan papan menu digital yang andal dengan LocalSignage.

Dirancang untuk restoran, kafe, toko ritel, hotel, klinik, dan lobi kantor, LocalSignage memutar konten dari penyimpanan lokal tanpa akun cloud atau layar hitam saat internet putus.

MENGAPA LOCALSIGNAGE (LOCAL-FIRST & OFFLINE)
• Pemutaran Lokal Sejati: Gambar, video HD/4K (tergantung perangkat), paket HTML5, dan playlist tersimpan di perangkat dan berjalan lancar tanpa internet.
• Tanpa Akun & Tanpa Cloud: Tanpa pendaftaran dan tanpa unggah ke server luar; konten bisnis tetap di jaringan lokal Anda.
• Hotspot Lokal Cadangan: Tidak ada router Wi-Fi? Aktifkan hotspot lokal di perangkat Android 8+ yang kompatibel untuk terhubung dan memperbarui layar.

ATUR DALAM 3 LANGKAH (TANPA SOFTWARE PC)
1. Buka LocalSignage di layar untuk menampilkan kode QR, IP lokal, dan kode pairing 6 digit.
2. Pindai QR atau buka alamat lokal di browser HP, tablet, atau PC pada Wi-Fi yang sama.
3. Unggah media, buat scene, playlist, atau jadwal lalu tekan Putar—setelah itu browser boleh ditutup.

MULTI-FORMAT, TATA LETAK 2 ZONA & JADWAL
• Slideshow Gambar: JPG, PNG, WebP, GIF, BMP, AVIF dengan durasi, mode fit/crop, latar blur (Android 12+), dan transisi (fade, slide, zoom).
• Loop Video: Pemutaran MP4, WebM, MKV, MOV berakselerasi perangkat keras via Media3 dengan kontrol volume, bisu, dan kecepatan.
• Teks Berjalan & Overlay: Pengumuman layar penuh dan ticker dengan font, warna, dan kecepatan kustom.
• Layar Penuh & 2 Zona: Template Utama + Sidebar (Main + Sidebar) untuk memadukan video/poster dengan info samping.
• HTML5 & Dashboard Web: Paket lokal HTML5/ZIP atau halaman intranet HTTPS dengan muat ulang otomatis.
• Siaran Langsung Lokal: Putar stream HLS (.m3u8), MPEG-DASH (.mpd), dan RTSP.
• Jadwal & Cadangan Offline: Jadwal mingguan, orientasi potret/lanskap, serta ekspor/impor proyek offline.

MANAJEMEN MULTI-LAYAR VIA LAN
Temukan dan pasangkan banyak layar di jaringan lokal lewat NSD/mDNS atau cadangan UDP. Kelola grup perangkat, pantau status langsung, dan kirim playlist khusus per layar.

KEANDALAN KOMERSIAL 24/7
Layanan latar depan, mode launcher Home/Kios opsional, mulai otomatis saat boot (mengikuti kebijakan Android/pabrikan), layar tetap menyala, layar penuh imersif, log operasi, dan pemulihan kesalahan otomatis.

UJI COBA, LANGGANAN PRO & LISENSI SEUMUR HIDUP
• Uji Coba Penuh 7 Hari: Coba semua fitur sejak pertama dibuka tanpa kartu pembayaran.
• Mode Dasar Setelahnya: Konten yang ada tetap diputar; penambahan baru dibatasi untuk gambar/video dasar (hingga 10 media dan 1 playlist dasar).
• Upgrade Pro Opsional: Buka semua fitur lewat langganan bulanan/tahunan Google Play atau pembelian sekali bayar Lifetime.
• Ketentuan Lisensi: Pembelian terikat akun Google Anda dan dapat dipulihkan di perangkat yang kompatibel. Langganan memerlukan verifikasi berkala Google Play (masa tenggang offline hingga 7 hari); untuk operasional offline jangka panjang disarankan Lifetime.

TANYA JAWAB
T: Apakah pemutaran bisa berjalan tanpa internet?
J: Ya. Media lokal, playlist, dan jadwal diputar secara offline langsung dari perangkat.

T: Perlu software PC atau akun cloud?
J: Tidak. Semua dikelola dari browser web standar di jaringan Wi-Fi lokal yang sama.
```
