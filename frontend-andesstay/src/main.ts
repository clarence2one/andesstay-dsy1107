import { bootstrapApplication } from '@angular/platform-browser';
import { MsalRedirectComponent } from '@azure/msal-angular';
import { appConfig } from './app/app.config';
import { AppComponent } from './app/app.component';

// Primero se procesa el redirect de Azure AD (si venimos de vuelta del login), y recien
// despues se arranca la app. Sin esto, al volver del login a veces se aterriza en /login
// y hay que volver a apretar "Iniciar sesion".
bootstrapApplication(MsalRedirectComponent, appConfig)
  .then(() => bootstrapApplication(AppComponent, appConfig))
  .catch((err) => console.error(err));
