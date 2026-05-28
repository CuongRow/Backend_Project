package com.example.car_selling.config;

import com.example.car_selling.model.User;
import com.example.car_selling.model.Vehicle;
import com.example.car_selling.model.enums.*;
import com.example.car_selling.repository.UserRepository;
import com.example.car_selling.repository.VehicleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final VehicleRepository vehicleRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, VehicleRepository vehicleRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.vehicleRepository = vehicleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // Create users
        if (userRepository.count() == 0) {
            User admin = new User("Admin Manager", "admin@automarket.com",
                    passwordEncoder.encode("admin123"), "0901234567", Role.ADMIN);
            userRepository.save(admin);

            User user1 = new User("John Smith", "john@example.com",
                    passwordEncoder.encode("user123"), "0912345678", Role.USER);
            userRepository.save(user1);

            User user2 = new User("Sarah Johnson", "sarah@example.com",
                    passwordEncoder.encode("user123"), "0923456789", Role.USER);
            userRepository.save(user2);
        }

        // Create vehicles
        if (vehicleRepository.count() == 0) {
            // Toyota
            createVehicle("Toyota", "Camry", 2024, 28500, 0, FuelType.GASOLINE, Transmission.AUTOMATIC,
                    BodyType.SEDAN, "2.5L", "Pearl White", 203, 5,
                    "The Toyota Camry is a midsize sedan known for its reliability, fuel efficiency, and comfortable ride. Features include a 10.5-inch touchscreen, wireless Apple CarPlay, and Toyota Safety Sense 3.0.",
                    "https://upload.wikimedia.org/wikipedia/commons/e/ef/Toyota_Camry_%28XV70%29_IMG_9081.jpg");

            createVehicle("Toyota", "RAV4", 2024, 32350, 0, FuelType.HYBRID, Transmission.CVT,
                    BodyType.SUV, "2.5L", "Midnight Black", 219, 5,
                    "The Toyota RAV4 Hybrid combines efficiency with capability. All-wheel drive, 41 mpg combined, and packed with advanced safety features make it the perfect family SUV.",
                    "https://upload.wikimedia.org/wikipedia/commons/9/9f/Toyota_RAV4_Plug-in_Hybrid_GR_Sport_IMG_9891.jpg");

            createVehicle("Toyota", "Supra", 2024, 56250, 0, FuelType.GASOLINE, Transmission.AUTOMATIC,
                    BodyType.SPORTS, "3.0L", "Renaissance Red", 382, 2,
                    "The legendary Toyota GR Supra returns with a turbocharged inline-6, rear-wheel drive, and head-turning design. 0-60 mph in just 3.9 seconds.",
                    "https://upload.wikimedia.org/wikipedia/commons/1/19/D%C3%BClmen%2C_Auto_Bertels%2C_Toyota_GR_Supra_--_2021_--_9586.jpg");

            // Honda
            createVehicle("Honda", "Civic", 2024, 24950, 0, FuelType.GASOLINE, Transmission.CVT,
                    BodyType.SEDAN, "2.0L", "Sonic Gray", 158, 5,
                    "The Honda Civic continues to set the standard for compact sedans. With a refined interior, responsive handling, and excellent fuel economy, it's the smart choice.",
                    "https://upload.wikimedia.org/wikipedia/commons/e/e4/Honda_civic_004.jpg");

            createVehicle("Honda", "CR-V", 2024, 33150, 0, FuelType.HYBRID, Transmission.CVT,
                    BodyType.SUV, "2.0L", "Canyon River Blue", 204, 5,
                    "The Honda CR-V Hybrid delivers exceptional versatility with a spacious interior, 40 mpg combined, and Honda Sensing suite of safety features.",
                    "https://upload.wikimedia.org/wikipedia/commons/0/03/Honda_CR-V_%286th_generation%29_hybrid_DSC_7919.jpg");

            createVehicle("Honda", "Accord", 2024, 29690, 0, FuelType.GASOLINE, Transmission.CVT,
                    BodyType.SEDAN, "1.5L Turbo", "Platinum White", 192, 5,
                    "The Honda Accord offers premium features in a midsize package. Turbocharged performance, Google built-in, and a stunning design inside and out.",
                    "https://upload.wikimedia.org/wikipedia/commons/d/d4/HONDA_ACCORD_%28CP1-CP3%29_China_%287%29.jpg");

            // BMW
            createVehicle("BMW", "3 Series", 2024, 44450, 5200, FuelType.GASOLINE, Transmission.AUTOMATIC,
                    BodyType.SEDAN, "2.0L Turbo", "Alpine White", 255, 5,
                    "The BMW 3 Series is the benchmark for sport sedans. Featuring BMW's latest iDrive 8.5 system, dynamic handling, and a luxurious cabin that sets new standards.",
                    "https://upload.wikimedia.org/wikipedia/commons/f/ff/BMW_3_SERIES_LWB_SEDAN_%28G28%29_China_%283%29.jpg");

            createVehicle("BMW", "X5", 2024, 65200, 3800, FuelType.GASOLINE, Transmission.AUTOMATIC,
                    BodyType.SUV, "3.0L Turbo", "Phytonic Blue", 335, 5,
                    "The BMW X5 combines athletic performance with luxury comfort. xDrive all-wheel drive, panoramic sunroof, and a 12.3-inch digital instrument cluster.",
                    "https://upload.wikimedia.org/wikipedia/commons/4/4e/BMW_X5_M_%28G05%29_1X7A7047.jpg");

            createVehicle("BMW", "M4", 2024, 79300, 1200, FuelType.GASOLINE, Transmission.AUTOMATIC,
                    BodyType.COUPE, "3.0L Twin-Turbo", "Isle of Man Green", 473, 4,
                    "The BMW M4 is a high-performance coupe that delivers thrilling driving dynamics. With M-specific suspension, exhaust, and aerodynamics, every drive is an event.",
                    "https://upload.wikimedia.org/wikipedia/commons/d/d2/BMW_M4_Convertible.jpg");

            // Mercedes-Benz
            createVehicle("Mercedes-Benz", "C-Class", 2024, 46250, 4100, FuelType.GASOLINE, Transmission.AUTOMATIC,
                    BodyType.SEDAN, "2.0L Turbo", "Obsidian Black", 255, 5,
                    "The Mercedes-Benz C-Class redefines luxury in the compact segment. MBUX infotainment, 64-color ambient lighting, and S-Class-inspired design language.",
                    "https://upload.wikimedia.org/wikipedia/commons/7/78/Mercedes_C-Class%2C_TWB_2018%2C_Friedrichshafen_%28OW1A0629%29.jpg");

            createVehicle("Mercedes-Benz", "GLE", 2024, 62150, 7600, FuelType.GASOLINE, Transmission.AUTOMATIC,
                    BodyType.SUV, "2.0L Turbo", "Polar White", 255, 5,
                    "The Mercedes-Benz GLE is a luxury midsize SUV with E-ACTIVE BODY CONTROL, MBUX with augmented reality navigation, and an interior that pampers every passenger.",
                    "https://upload.wikimedia.org/wikipedia/commons/8/8d/Mercedes-Benz_GLE_350_d_4MATIC_AMG_Line_%28V_167%29_%E2%80%93_h_09022020.jpg");

            createVehicle("Mercedes-Benz", "AMG GT", 2024, 131850, 980, FuelType.GASOLINE, Transmission.DCT,
                    BodyType.SPORTS, "4.0L V8 Twin-Turbo", "Brilliant Blue", 577, 2,
                    "The Mercedes-AMG GT is a hand-crafted masterpiece. Twin-turbocharged V8, AMG RIDE CONTROL+, and an exhaust note that stirs the soul.",
                    "https://upload.wikimedia.org/wikipedia/commons/e/e5/Mercedes-AMG_GT_Black_Series_IMG_0331.jpg");

            // Audi
            createVehicle("Audi", "A4", 2024, 41100, 3200, FuelType.GASOLINE, Transmission.AUTOMATIC,
                    BodyType.SEDAN, "2.0L TFSI", "Mythos Black", 261, 5,
                    "The Audi A4 delivers progressive design and cutting-edge technology. Quattro all-wheel drive, Virtual Cockpit Plus, and a refined 2.0T engine.",
                    "https://upload.wikimedia.org/wikipedia/commons/b/ba/Audi_A4_B9_sedans_%28FL%29_1X7A6817.jpg");

            createVehicle("Audi", "Q7", 2024, 60800, 6400, FuelType.GASOLINE, Transmission.AUTOMATIC,
                    BodyType.SUV, "2.0L TFSI", "Glacier White", 261, 7,
                    "The Audi Q7 is a three-row luxury SUV with available adaptive air suspension, dual touchscreen MMI system, and Audi's legendary quattro all-wheel drive.",
                    "https://upload.wikimedia.org/wikipedia/commons/3/3d/Audi_Q7_V12_TDI%2C_EBACE_2018%2C_Le_Grand-Saconnex_%28BL7C0651%29.jpg");

            createVehicle("Audi", "e-tron GT", 2024, 106500, 450, FuelType.ELECTRIC, Transmission.AUTOMATIC,
                    BodyType.SEDAN, "Electric", "Tactical Green", 522, 5,
                    "The Audi e-tron GT is a stunning all-electric grand tourer. Dual motors, 238-mile range, 800V charging architecture, and jaw-dropping design.",
                    "https://upload.wikimedia.org/wikipedia/commons/4/4f/Audi_e-tron_GT_DSC_7343.jpg");

            // Lexus
            createVehicle("Lexus", "ES", 2024, 42490, 2800, FuelType.HYBRID, Transmission.CVT,
                    BodyType.SEDAN, "2.5L", "Eminent White", 215, 5,
                    "The Lexus ES Hybrid combines serene luxury with exceptional efficiency. Mark Levinson audio, 14-inch touchscreen, and Lexus Safety System+ 3.0.",
                    "https://upload.wikimedia.org/wikipedia/commons/b/b3/LEXUS_ES_300h%28XZ10%29_China.jpg");

            createVehicle("Lexus", "RX", 2024, 50740, 4100, FuelType.HYBRID, Transmission.AUTOMATIC,
                    BodyType.SUV, "2.5L", "Cloudburst Gray", 246, 5,
                    "The Lexus RX sets the standard for luxury crossovers. Bold spindle grille design, Hybrid powertrain, and an interior crafted with meticulous attention to detail.",
                    "https://upload.wikimedia.org/wikipedia/commons/9/9b/Lexus_RX_450h%2B_%28AALH16%29_1X7A7080.jpg");

            createVehicle("Lexus", "LC", 2024, 98550, 620, FuelType.GASOLINE, Transmission.AUTOMATIC,
                    BodyType.COUPE, "5.0L V8", "Infrared", 471, 4,
                    "The Lexus LC is a breathtaking luxury coupe with a naturally aspirated 5.0L V8, 10-speed automatic, and one of the most beautiful designs on the road today.",
                    "https://upload.wikimedia.org/wikipedia/commons/c/ca/Lexus_LC_Convertible_IMG_3921.jpg");

            // Porsche
            createVehicle("Porsche", "911 Carrera", 2024, 116950, 1100, FuelType.GASOLINE, Transmission.DCT,
                    BodyType.SPORTS, "3.0L Twin-Turbo", "Guards Red", 379, 4,
                    "The Porsche 911 Carrera is the quintessential sports car. Rear-engine layout, PDK transmission, and driving dynamics that set the benchmark for the entire industry.",
                    "https://upload.wikimedia.org/wikipedia/commons/c/c9/Porsche_911_Carrera_Turbo_Nr._1_in_the_Porsche-Museum_%282009%29_IMG_7421.jpg");

            createVehicle("Porsche", "Cayenne", 2024, 76550, 5200, FuelType.GASOLINE, Transmission.AUTOMATIC,
                    BodyType.SUV, "3.0L V6 Turbo", "Carrara White", 348, 5,
                    "The Porsche Cayenne proves that SUVs can be thrilling to drive. Sports car DNA in an SUV body, with a luxurious interior and cutting-edge technology.",
                    "https://upload.wikimedia.org/wikipedia/commons/f/ff/Porsche_Cayenne_Coup%C3%A9_GTS_1X7A7224.jpg");

            createVehicle("Porsche", "Taycan", 2024, 92150, 800, FuelType.ELECTRIC, Transmission.AUTOMATIC,
                    BodyType.SEDAN, "Electric", "Frozen Blue", 402, 5,
                    "The Porsche Taycan is the electric sports sedan that proves EVs can be truly exciting. 800V architecture, stunning performance, and unmistakable Porsche DNA.",
                    "https://upload.wikimedia.org/wikipedia/commons/8/85/Porsche_Taycan_IMG_0041.jpg");

            // Tesla
            createVehicle("Tesla", "Model 3", 2024, 40240, 0, FuelType.ELECTRIC, Transmission.AUTOMATIC,
                    BodyType.SEDAN, "Electric", "Ultra White", 283, 5,
                    "The Tesla Model 3 Highland brings a refreshed design, improved range up to 341 miles, and Tesla's industry-leading Autopilot technology. The future of driving.",
                    "https://upload.wikimedia.org/wikipedia/commons/0/09/Tesla_Model_3_in_M%C3%BCnchen_geparkt.jpg");

            createVehicle("Tesla", "Model Y", 2024, 44990, 0, FuelType.ELECTRIC, Transmission.AUTOMATIC,
                    BodyType.CROSSOVER, "Electric", "Quicksilver", 310, 5,
                    "The Tesla Model Y is the world's best-selling electric SUV. Spacious interior, over-the-air updates, Full Self-Driving capability, and 310 miles of range.",
                    "https://upload.wikimedia.org/wikipedia/commons/0/0d/Tesla_Model_Y_IMG_9499_%28cropped%29.jpg");

            createVehicle("Tesla", "Model S Plaid", 2024, 89990, 0, FuelType.ELECTRIC, Transmission.AUTOMATIC,
                    BodyType.SEDAN, "Tri-Motor Electric", "Midnight Cherry", 1020, 5,
                    "The Tesla Model S Plaid is the fastest accelerating production car ever. 0-60 in 1.99 seconds, 396-mile range, and the revolutionary yoke steering.",
                    "https://upload.wikimedia.org/wikipedia/commons/5/51/Tesla_Model_S_Plaid_Autofr%C3%BChling_Ulm_IMG_9321.jpg");

            // Ford
            createVehicle("Ford", "Mustang", 2024, 32515, 2100, FuelType.GASOLINE, Transmission.MANUAL,
                    BodyType.COUPE, "2.3L EcoBoost", "Vapor Blue", 315, 4,
                    "The Ford Mustang is an American icon reimagined. Dark Horse performance, 13.2-inch touchscreen, and design that honors 60 years of Mustang heritage.",
                    "https://upload.wikimedia.org/wikipedia/commons/1/1c/Ford_Mustang_VII_Convertible_Autofr%C3%BChling_Ulm_IMG_9339.jpg");

            createVehicle("Ford", "Bronco", 2024, 38900, 3400, FuelType.GASOLINE, Transmission.AUTOMATIC,
                    BodyType.SUV, "2.7L V6 EcoBoost", "Eruption Green", 330, 5,
                    "The Ford Bronco is built for adventure. Removable doors and roof, G.O.A.T. Modes terrain management, and trail-conquering capability.",
                    "https://upload.wikimedia.org/wikipedia/commons/a/a4/Ford_Bronco_front_view_captured_in_Poland.jpg");

            createVehicle("Ford", "F-150 Lightning", 2024, 54995, 0, FuelType.ELECTRIC, Transmission.AUTOMATIC,
                    BodyType.TRUCK, "Electric Dual Motor", "Iconic Silver", 580, 5,
                    "The Ford F-150 Lightning electrifies America's favorite truck. 300-mile range, Pro Power Onboard, BlueCruise hands-free driving, and instant torque.",
                    "https://upload.wikimedia.org/wikipedia/commons/1/1b/Ford_F-150_Lightning_CRI_05_2023_3639.jpg");

            // Chevrolet
            createVehicle("Chevrolet", "Corvette Stingray", 2024, 66300, 1800, FuelType.GASOLINE, Transmission.DCT,
                    BodyType.SPORTS, "6.2L V8", "Torch Red", 490, 2,
                    "The Chevrolet Corvette Stingray is mid-engine American supercar performance at a price that embarrasses European rivals. 0-60 in 2.9 seconds.",
                    "https://upload.wikimedia.org/wikipedia/commons/c/c9/Chevrolet_Corvette_Stingray_Convertible_%28C3%29_6301990.jpg");

            createVehicle("Chevrolet", "Equinox EV", 2024, 34995, 0, FuelType.ELECTRIC, Transmission.AUTOMATIC,
                    BodyType.SUV, "Electric", "Riptide Blue", 290, 5,
                    "The Chevrolet Equinox EV brings electric driving to the masses. 319-mile range, 17.7-inch diagonal display, and an affordable starting price.",
                    "https://upload.wikimedia.org/wikipedia/commons/a/a6/Chevrolet_Equinox_EV_Neos_N.JPG");

            // Hyundai
            createVehicle("Hyundai", "Tucson", 2024, 30850, 0, FuelType.HYBRID, Transmission.AUTOMATIC,
                    BodyType.SUV, "1.6L Turbo", "Amazon Gray", 226, 5,
                    "The Hyundai Tucson Hybrid features parametric jewel-like design, dual 12.3-inch screens, and outstanding fuel efficiency. Best value in the compact SUV segment.",
                    "https://upload.wikimedia.org/wikipedia/commons/3/37/Hyundai_Tucson_%28NX4%2C_SWB%29_IMG_9135.jpg");

            createVehicle("Hyundai", "IONIQ 6", 2024, 42450, 0, FuelType.ELECTRIC, Transmission.AUTOMATIC,
                    BodyType.SEDAN, "Electric", "Gravity Gold", 320, 5,
                    "The Hyundai IONIQ 6 is a streamlined electric sedan with 361-mile range, 800V ultra-fast charging (10-80% in 18 minutes), and World Car of the Year design.",
                    "https://upload.wikimedia.org/wikipedia/commons/5/5c/Hyundai_Ioniq_6_Auto_Zuerich_2023_1X7A0904.jpg");

            // Kia
            createVehicle("Kia", "EV6", 2024, 43350, 0, FuelType.ELECTRIC, Transmission.AUTOMATIC,
                    BodyType.CROSSOVER, "Electric", "Runway Red", 320, 5,
                    "The Kia EV6 GT-Line delivers exhilarating EV performance with head-turning design. 310-mile range, V2L power sharing, and augmented reality head-up display.",
                    "https://upload.wikimedia.org/wikipedia/commons/9/9c/Kia_EV6_GT_DSC_9155.jpg");

            createVehicle("Kia", "Telluride", 2024, 37490, 4800, FuelType.GASOLINE, Transmission.AUTOMATIC,
                    BodyType.SUV, "3.8L V6", "Midnight Lake Blue", 291, 8,
                    "The Kia Telluride is a three-row SUV that punches well above its class. Premium materials, second-row captain's chairs, and a commanding road presence.",
                    "https://upload.wikimedia.org/wikipedia/commons/c/c2/Kia_Telluride_%28ON%29_Washington_DC_Metro_Area%2C_USA_%287%29.jpg");

            createVehicle("Kia", "Stinger", 2024, 38090, 2200, FuelType.GASOLINE, Transmission.AUTOMATIC,
                    BodyType.SEDAN, "2.5L Turbo", "HiChroma Red", 300, 5,
                    "The Kia Stinger is a grand touring sedan with sports car performance. Twin-turbo power, rear-biased AWD, and design by former Audi designer Peter Schreyer.",
                    "https://upload.wikimedia.org/wikipedia/commons/5/5d/Kia_Stinger_003.jpg");
        }
    }

    private void createVehicle(String brand, String model, int year, double price, int mileage,
                                FuelType fuelType, Transmission transmission, BodyType bodyType,
                                String engineCapacity, String color, int horsepower, int seats,
                                String description, String imageUrl) {
        Vehicle vehicle = new Vehicle();
        vehicle.setBrand(brand);
        vehicle.setModel(model);
        vehicle.setYear(year);
        vehicle.setPrice(BigDecimal.valueOf(price));
        vehicle.setMileage(mileage);
        vehicle.setFuelType(fuelType);
        vehicle.setTransmission(transmission);
        vehicle.setBodyType(bodyType);
        vehicle.setEngineCapacity(engineCapacity);
        vehicle.setColor(color);
        vehicle.setHorsepower(horsepower);
        vehicle.setSeats(seats);
        vehicle.setDescription(description);
        vehicle.setImageUrl(imageUrl);
        vehicle.setAvailable(true);
        vehicleRepository.save(vehicle);
    }
}
