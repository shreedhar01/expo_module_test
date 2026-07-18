import MyModule, { AnotherModule } from "my-module";
import { StyleSheet, Text, View } from "react-native";

export default function Index() {
  const sum = AnotherModule.add(2, 3);

  return (
    <View style={styles.container}>
      <Text>MyModule loaded: {MyModule ? "yes" : "no"}</Text>
      <Text>{MyModule.hello("shreedhar kala")}</Text>
      <Text>AnotherModule loaded: {AnotherModule ? "yes" : "no"}</Text>
      <Text>AnotherModule.add(2, 3) = {sum}</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    alignItems: "center",
    justifyContent: "center",
  },
});
