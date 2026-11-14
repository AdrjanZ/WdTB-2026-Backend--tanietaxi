# Schemat bazy danych

Plik generują reguły projektu (panel Maven → Lifecycle → verify). Nie edytujcie go ręcznie.

Tabele: 6 (w tym tabele łączące @ManyToMany: driver_vehicle) · kolumny: 36 · relacje: 3 × @ManyToOne, 1 × @OneToMany, 1 × @OneToOne, 1 × @ManyToMany

| Tabela | Encja | Kolumny | Klucze obce |
|---|---|---|---|
| driver | Driver | 7 | user_account_id |
| ride | Ride | 11 | driver_id, tariff_id, user_account_id |
| tariff | Tariff | 6 | — |
| user_account | UserAccount | 5 | — |
| vehicle | Vehicle | 7 | — |

```mermaid
erDiagram
    driver {
        Long id PK
        Boolean active
        String full_name
        String license_number
        String phone
        BigDecimal rating
        Long user_account_id FK
    }
    ride {
        Long id PK
        String destination_address
        BigDecimal distance_km
        Long driver_id FK
        LocalDateTime ordered_at
        String pickup_address
        BigDecimal price
        Integer rating
        RideStatus status
        Long tariff_id FK
        Long user_account_id FK
    }
    tariff {
        Long id PK
        BigDecimal base_fare
        String name
        BigDecimal price_per_km
        LocalDate valid_from
        VehicleClass vehicle_class
    }
    user_account {
        Long id PK
        LocalDateTime created_at
        String display_name
        String email
        AccountRole role
    }
    vehicle {
        Long id PK
        Boolean active
        String brand
        String model
        String registration_number
        Integer seats
        VehicleClass vehicle_class
    }
    driver |o--o{ ride : "driver_id"
    driver }o--o{ vehicle : "driver_vehicle"
    tariff ||--o{ ride : "tariff_id"
    user_account |o--o| driver : "user_account_id"
    user_account ||--o{ ride : "user_account_id"
```
