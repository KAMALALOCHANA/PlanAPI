package GANESH.a6;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import GANESH.a1.PlanCategory;
import GANESH.a2.Plan;
import GANESH.a3.PlancategoryRepo;
import GANESH.a4.PlanRepo;
import GANESH.a5.Planservice;
@Service
public class Planserviceimpl implements Planservice {

	@Autowired
	private PlanRepo planRepo;
	 
	@Autowired
	private PlancategoryRepo planCategoryRepo;
	@Override
	public Map<Integer, String> getPlanCategories() {
		// TODO Auto-generated method stub
		
		List<PlanCategory> categories=planCategoryRepo.findAll();
		
		Map<Integer, String> categoryMap= new HashMap<>();
		
		categories.forEach(category->{
			categoryMap.put(category.getCategoryId(),category.getCategoryName());
		});
		return categoryMap;
	}

	@Override
	public boolean savePlan(Plan plan) {
		// TODO Auto-generated method stub
		
		Plan saved=planRepo.save(plan);
//		if(saved.getPlanId()!= null)
//		{
//			return true;
//		}
//		else {
//			return false;
//		}
//	
		return saved.getPlanId()!=null;
	}

	@Override
	public List<Plan> getAllPlans() {
		// TODO Auto-generated method stub
		return planRepo.findAll();
	}

	@Override
	public Plan getPlanById(Integer planId) {
		// TODO Auto-generated method stub
		
		Optional<Plan>findById=planRepo.findById(planId);
		if(findById.isPresent())
		{
			return  findById.get();
		}
		return null;
	}

	@Override
	public boolean updatePlan(Plan plan) {
		// TODO Auto-generated method stub
		Plan save=planRepo.save(plan);//(upsert)
		return plan.getPlanId()!=null;
		
		
	}

	@Override
	public boolean deletePlanById(Integer planId) {
		// TODO Auto-generated method stub
		boolean status=false;
		try {
			planRepo.deleteById(planId);
			  status=true;
		}  catch(Exception e)
		{
			e.printStackTrace();
		}
		return status;
	}

	@Override
	public boolean planStatusChange(Integer planId, String status) {
		// TODO Auto-generated method stub
		Optional<Plan> findById=planRepo.findById(planId);
		if(findById.isPresent())
		{
			Plan plan=findById.get();
			plan.setActivesw(status);
			planRepo.save(plan);
			return true;
		}
		return false;
		
	}

}
