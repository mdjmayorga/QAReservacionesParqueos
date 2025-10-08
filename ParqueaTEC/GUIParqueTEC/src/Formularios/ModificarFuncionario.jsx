import RUDFuncionario from "./RUDFuncionario.jsx"
import ButtonSubmint from "../Componets/ButtonSubmit.jsx"

export default function ModificarFuncionario()
{
    const button = <ButtonSubmint label="Modificar "/>

    const modificar = function (info)
    {
        console.log("Modificar")
        console.log(info);
        
    }

    return (
        <RUDFuncionario label="Modificar" button={button} accion={modificar} editable={true}/>
    )
}

