import RUDFuncionario from "./RUDFuncionario.jsx"
import Container from '@mui/material/Container';

export default function ConsultarFuncionario()
{
    const button = <Container sx={{display:"flex", justifyContent: 'flex-end', paddingBottom:3}}></Container>
    return (
        <RUDFuncionario label="Consultar" button={button}/>
    )
}