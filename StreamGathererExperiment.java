import module java.base;


public class StreamGathererExperiment {
    
    
    public static void main(String[] args) throws Exception {
        Random random = new Random();
        List<Integer> randomNumbers = new ArrayList<>();
        
        for(int i = 0; i < 200; i++) {
            int randomValue = random.nextInt(10_00);
            randomNumbers.add(randomValue);
        }
        
        // This is too many nested lists; surely we wanted this to be Stream<Integer> to Stream<List<Integer>>? 
        List<List<String>> congruenceClasses = randomNumbers.stream()
            .gather(new ClassesModuloSeven())
            .map(e -> e.stream().map(k -> {
                try {
                    Thread.sleep(10);
                    return k + "a" + System.currentTimeMillis();
                } catch(Exception m) {
                    throw new RuntimeException(m);
                }
                }
            ).toList())
            .toList();
        
        System.out.println("n mod 7 = 0: " + congruenceClasses.get(0));
        System.out.println("n mod 7 = 1: " + congruenceClasses.get(1));
        System.out.println("n mod 7 = 2: " + congruenceClasses.get(2));
        System.out.println("n mod 7 = 3: " + congruenceClasses.get(3));
        System.out.println("n mod 7 = 4: " + congruenceClasses.get(4));
        System.out.println("n mod 7 = 5: " + congruenceClasses.get(5));
        System.out.println("n mod 7 = 6: " + congruenceClasses.get(6));
    }
    
    static class ClassesModuloSeven implements Gatherer<Integer, List<List<Integer>>, List<Integer>> {
            
        // There are 7 congruence classes mod 7
        public Supplier<List<List<Integer>>> initializer() {
            return () -> {
                return List.of(
                    new ArrayList<>(),
                    new ArrayList<>(),
                    new ArrayList<>(),
                    new ArrayList<>(),
                    new ArrayList<>(),
                    new ArrayList<>(),
                    new ArrayList<>()
                );
            };
        }
        
        public Integrator<List<List<Integer>>, Integer, List<Integer>> integrator() {
            return Integrator.of(
                (lists, newElement, downstream) -> {
                    final int number = newElement % 7;
                    
                    switch(number) {
                            case 0:
                                lists.get(0).add(newElement);
                                break;
                            case 1:
                                lists.get(1).add(newElement);
                                break;
                            case 2:
                                lists.get(2).add(newElement);
                                break;
                            case 3:
                                lists.get(3).add(newElement);
                                break;
                            case 4:
                                lists.get(4).add(newElement);
                                break;
                            case 5:
                                lists.get(5).add(newElement);
                                break;
                            case 6:
                                lists.get(6).add(newElement);
                                break;
                            default:
                                return false;
                            
                    }
                    
                    return true;
                }
            );
        }
        
        // Just add everything to each class
        public BinaryOperator<List<List<Integer>>> combiner() {
            return (leftList, rightList) -> {
                leftList.get(0).addAll(rightList.get(0));
                leftList.get(1).addAll(rightList.get(1));
                leftList.get(2).addAll(rightList.get(2));
                leftList.get(3).addAll(rightList.get(3));
                leftList.get(4).addAll(rightList.get(4));
                leftList.get(5).addAll(rightList.get(5));
                leftList.get(6).addAll(rightList.get(6));
                return leftList;
            };
        }
        
        // Just give the stream the whole collection of lists
        public BiConsumer<List<List<Integer>>, Downstream<? super List<Integer>>> finisher() {
            return (lists, downstream) -> {
                downstream.push(lists.get(0));
                downstream.push(lists.get(1));
                downstream.push(lists.get(2));
                downstream.push(lists.get(3));
                downstream.push(lists.get(4));
                downstream.push(lists.get(5));
                downstream.push(lists.get(6));
            };
        }
    }
}