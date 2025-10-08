import RUDFuncionario from "./RUDFuncionario.jsx"
import ButtonSubmint from "../Componets/ButtonSubmit.jsx"

export default function EliminarFuncionario()
{
    const button = <ButtonSubmint label="Eliminar"/>

    const eliminar = function (info)
    {
        console.log("Elimiar")
        console.log(info);
        
    }

    return (
        <RUDFuncionario label="Eliminar" button={button} accion={eliminar}/>
    )
}