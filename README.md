# Reworked TPA (Velocity)

A modern, cross-server `/tpa` system built for the Velocity proxy.

Supports fast teleport requests between players across multiple backend servers.

---

## ✨ Features

- `/tpa <player>` – send teleport request
- `/tpaccept` – accept teleport request
- `/tpdeny` – deny teleport request
- Cross-server teleport support (Velocity proxy)
- Lightweight and fast request handling
- UUID-based request tracking
- Clean API-ready architecture

---

## 🚀 Installation

1. Download the latest release from GitHub Releases
2. Place the `.jar` file into your Velocity `plugins/` folder
3. Restart your proxy
4. Configure permissions if needed

---

## ⚙️ Commands

| Command | Description |
|--------|-------------|
| `/tpa <player>` | Send a teleport request |
| `/tpaccept` | Accept an incoming request |
| `/tpdeny` | Deny an incoming request |

---

## 🌐 Cross-Server Support

Reworked TPA works entirely through the Velocity proxy layer, meaning:

- Players can send requests across different backend servers
- Teleportation is handled via proxy connection switching

---

## 🧠 How It Works

1. Player A sends a request to Player B
2. Request is stored in `RequestStore`
3. If accepted, Velocity moves Player A to Player B’s server
4. Teleport completes on the proxy layer
