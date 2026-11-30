package day19;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FileEx01 {

	public static void main(String[] args) {
		// write.txt를 읽어들여 map 저장
		
		// 명단 출력 / 합계, 평균 출력
		// 점수가 80점 이상인 학생 명단 출력 => 인원수 명명인지 출력
		
		Map<String,Integer> map = new HashMap<>();
		
		try {
			BufferedReader br = new BufferedReader(new FileReader("writer.txt"));
			
			while(true) {
				String line = br.readLine();
				if(line==null) {
					break;
				}
//				String name = line.substring(0,line.indexOf(","));
//				int score = Integer.paseInt(line.substring(line.indexOf(",")+1));
				String[] arr = line.split(",");
				String name = arr[0];
				int score = Integer.parseInt(arr[1]);
				map.put(name, score);	
				
			}
			
			//명단출력
			System.out.println("-- 전체 명단 --");
			map.keySet().stream()
				.sorted()
				.forEach(n-> System.out.println(n + ":" + map.get(n)));
			
			
			// 점수가 80점 이상인 학생 명단 출력
			System.out.println("-- 80점 이상자 명단 (점수 내림차순) --");
			map.keySet().stream()
				.filter(n->map.get(n) >= 80)
				.sorted(new Comparator<String>() {

					@Override
					public int compare(String o1, String o2) {
						// TODO Auto-generated method stub
						return map.get(o2)-map.get(o1);
					}


				})
				.forEach(n->System.out.println(n + ":" + map.get(n)));
	
			// 점수가 80점 이상인 학생 명단 출력
			int sum = map.values().stream()
					.filter(n->n>=80)
					.mapToInt(Integer::intValue).sum();
			
			long cnt = map.values().stream()
					.filter(n->n>=80)
					.count();
			
			System.out.println("------------------------");
			System.out.println("80점 이상인 사람 수 : " + cnt);
			System.out.println("80점 이상 총점 : " + sum);
			
			// 강사 방식 : entrySet 으로 stream 빼내서 사용
			Map<String,Integer> result = map.entrySet().stream()
				.filter(n->n.getValue() >=80)
				.collect(Collectors.toMap(k->k.getKey(), v->v.getValue()));
			System.out.println(result);
			
			
			br.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 

	}

}
