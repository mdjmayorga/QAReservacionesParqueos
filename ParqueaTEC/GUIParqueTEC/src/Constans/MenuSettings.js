import SearchIcon from '@mui/icons-material/Search';
import LocalParkingIcon from '@mui/icons-material/LocalParking';
import PeopleAltIcon from '@mui/icons-material/PeopleAlt';
import AssessmentOutlinedIcon from '@mui/icons-material/AssessmentOutlined';
import AddCircleOutlinedIcon from '@mui/icons-material/AddCircleOutlined';
import ModeEditOutlinedIcon from '@mui/icons-material/ModeEditOutlined';
import DeleteOutlinedIcon from '@mui/icons-material/DeleteOutlined';
import PersonSearchOutlinedIcon from '@mui/icons-material/PersonSearchOutlined';
import FindInPageOutlinedIcon from '@mui/icons-material/FindInPageOutlined';

export const MenuEncargado = 
{
  Funcionario :{
    Label: "Gestion Funcionarios",
    Opciones:{
      Consulta:{ 
        name: "Consulta Funcionario", 
        icon: <SearchIcon/>},}
    },
  Reportes :{
    Label: "Reportes",
    Opciones:
    {
      Estacionamientos:{ 
        name: "Estacionamientos Registrados", 
        icon: <LocalParkingIcon/>},
      Funcionarios:{ 
        name: "Funcionarios", 
        icon: <PeopleAltIcon/>},
      FranjaHoraria:{ 
        name: "Estadistico Franja Horarias", 
        icon: <AssessmentOutlinedIcon/>}}
  }
};

export const MenuAdmin = 
{
  Funcionario :{
    Label: "Gestion de Funcionarios",
    Opciones:{
      Agregar:{ 
        name: "Agregar Funcionario", 
        icon: <AddCircleOutlinedIcon/>},
      Modificar:{ 
        name: "Modificar Funcionario", 
        icon: <ModeEditOutlinedIcon/>},
      Eliminar:{ 
        name: "Eliminar Funcionario", 
        icon: <DeleteOutlinedIcon/>},
      Consultar:{ 
        name: "Consultar Funcionario", 
        icon: <PersonSearchOutlinedIcon/>}}
  },
  Estacionamiento :{
    Label: "Gestion de Estacionamientos",
    Opciones:{
      Agregar:{ 
        name: "Agregar Estacionamiento", 
        icon: <AddCircleOutlinedIcon/>},
      Modificar:{ 
        name: "Modificar Estacionamiento", 
        icon: <ModeEditOutlinedIcon/>},
      Consultar:{ 
        name: "Consultar Estacionamiento", 
        icon: <FindInPageOutlinedIcon/>}}
  },
  Reportes :{
    Label: "Reportes",
    Opciones:
    {
      Estacionamientos:{ 
        name: "Estacionamientos Registrados", 
        icon: <LocalParkingIcon/>},
      Funcionarios:{ 
        name: "Funcionarios", 
        icon: <PeopleAltIcon/>},
      FranjaHoraria:{ 
        name: "Estadistico Franja Horarias", 
        icon: <AssessmentOutlinedIcon/>}}
  }
};