import { Component } from '@angular/core';
import { RegisterComponent } from './register/register';
import { UserListComponent } from './user-list/user-list';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RegisterComponent, UserListComponent], // must include your components here
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class App {}
