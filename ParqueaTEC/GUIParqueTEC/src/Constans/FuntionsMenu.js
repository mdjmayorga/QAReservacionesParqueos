import { Link } from "react-router-dom";

export function llamarAgregarUsuario (event)
{
    console.log("Agregar Usuario");
    return(
        <Link to="/login">Dashboard</Link>
    )
};

export const llamarModificarUsuario = (event) => {
    event.preventDefault();
    console.log("Modificar Usuario");
};
