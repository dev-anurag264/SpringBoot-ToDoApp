package todo.project.service;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import todo.project.model.ToDo;
import todo.project.repository.ToDoRepository;
@Service
public class ToDoService {
	private final ToDoRepository repo;
	public ToDoService(ToDoRepository repo) {
		this.repo = repo;
	}
	//getall
	public List<ToDo> getAllToDos(){
		return repo.findAll();
	}
	//getbyID
	public Optional<ToDo> getbyID(Long id){
		return repo.findById(id);
	}
	//update
	public ToDo update(Long id, ToDo todo) {
		ToDo existing=repo.findById(id).orElseThrow();
		existing.setTitle(todo.getTitle());
		existing.setCompleted(todo.isCompleted());
		return repo.save(existing);
	}
	//Save
	public ToDo save(ToDo todo) {
		return repo.save(todo);
	}
	//delete
	public void delete(Long id) {
	 repo.deleteById(id);
	}
}
