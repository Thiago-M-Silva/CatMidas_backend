import { Component } from '@angular/core';
import { MatButtonModule } from '@angular/material/button';


@Component({
  standalone: false,
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css'],
})
export class AppComponent {
  title = 'CatMidas';
  creditos = 'Feito por Thiago Marcos da Silva'

}
