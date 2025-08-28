from Clases.Vehiculo import *

class Automovil(Vehiculo):
    def __init__(self, Fecha_fabricacion, Vin_chasis, Vin_motor, marca, modelo, precio):
        super().__init__(Fecha_fabricacion, Vin_chasis, Vin_motor)
        self.marca = marca
        self.modelo = modelo
        self.precio = precio

    def __str__(self):
        return (f"Fecha de fabricacion {self._Fecha_fabricacion}\n"
                f"Vin chasis {self._Vin_chasis}\n"
                f"Vin motor {self._Vin_motor}\n"
                f"Marca {self.marca}\n"
                f"Modelo {self.modelo}\n"
                f"precio {self.precio}")