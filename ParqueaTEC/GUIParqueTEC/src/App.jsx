import React from "react";
import Login from "./pages/login.jsx";
import Home from "./pages/home.jsx";
import { Routes, Route} from "react-router-dom";
import { AgregarFuncionario } from "./Formularios/AgregarFuncionario.jsx";
import { RUFuncionario } from './Formularios/RUDFuncionario.jsx';
import { AgregarEstacionamiento} from './Formularios/AgregarEstacionamiento';
import { Listar } from "./Reportes/InformeTabla.jsx";
import { FranjaHoraria} from "./Reportes/FranjaHoraria.jsx"
import { ModificarEstacionamiento } from "./Formularios/ModificarEstacionamiento.jsx";
import ConsultarFuncionario from "./Formularios/ConsultarFuncionario.jsx";
import EliminarFuncionario from "./Formularios/EliminarFuncionario.jsx"
import ModificarFuncionario from "./Formularios/ModificarFuncionario.jsx";
import ConsultarEstacionamiento from "./Formularios/ConsultarEstacionamiento";

//Test

function App() {
  return (
    <div>
      <Routes>
        <Route index element={<Login />} />
        <Route path="home" element={<Home />}>
          <Route path="agregarfuncionario" element={<AgregarFuncionario/>} />
          <Route path="modificarfuncionario" element={<ModificarFuncionario />} />
          <Route path="eliminarfuncionario" element={<EliminarFuncionario />} />
          <Route path="consultarfuncionario" element={<ConsultarFuncionario />} />
          <Route path="agregarestacionamiento" element={<AgregarEstacionamiento />} />
          <Route path="modificarestacionamiento" element={<ModificarEstacionamiento />} />
          <Route path="consultarestacionamiento" element={<ConsultarEstacionamiento />} />
          <Route path="funcionariosreportes" element={<Listar tipo="Funcionario" titulo="Reporte Funcionarios"/>} />
          <Route path="estacionamientosreportes" element={<Listar tipo="Estacionamiento" titulo="Reporte de Estacionamientos"/>} />
          <Route path="franjahorariareportes" element={<FranjaHoraria/>} />
        </Route>
        <Route path="login" element={<Login />}></Route>
        <Route path="*" element={<Home />} />
      </Routes>
    </div>
  );
}

export default App;