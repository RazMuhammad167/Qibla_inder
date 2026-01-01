package com.example.qiblafinder.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import android.os.Bundle;
import android.view.ViewGroup;

import com.example.qiblafinder.R;
import com.example.qiblafinder.adapters.ViewPager2Adapter;
import com.example.qiblafinder.modelClasses.AsmaulHusna;

import java.util.ArrayList;

public class NinetyNineNamesActivity extends AppCompatActivity {
    ViewPager2 viewPager2;
    ViewPager2Adapter viewPager2Adapter;
    public static ArrayList<AsmaulHusna> arrayList = new ArrayList<>();




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ninety_nine_names);

        viewPager2 = findViewById(R.id.viewPager2);
        arrayList = new ArrayList<>();

        arrayList.add(new AsmaulHusna("ٱلْرَّحْمَـانُ","The Most or Entirely Merciful"));
        arrayList.add(new AsmaulHusna("ٱلْرَّحِيْمُ","The Bestower of Mercy"));
        arrayList.add(new AsmaulHusna("ٱلْمَلِكُ","The King and Owner of Dominion"));
        arrayList.add(new AsmaulHusna("ٱلْقُدُّوسُ","The Absolutely Pure"));
        arrayList.add(new AsmaulHusna("ٱلْسَّلَامُ","The Perfection and Giver of Peace"));
        arrayList.add(new AsmaulHusna("ٱلْمُؤْمِنُ","The One Who gives Emaan and Security"));
        arrayList.add(new AsmaulHusna("ٱلْمُهَيْمِنُ","The Guardian, The Witness, The Overseer"));
        arrayList.add(new AsmaulHusna("ٱلْعَزِيزُُ","The All Mighty"));
        arrayList.add(new AsmaulHusna("ٱلْجَبَّارُُ","The Compeller, The Restorer"));
        arrayList.add(new AsmaulHusna("ٱلْمُتَكَبِّرُُ","The Supreme, The Majestic"));
        arrayList.add(new AsmaulHusna("ٱلْخَالِقُُ","The Creator, The Maker"));
        arrayList.add(new AsmaulHusna("ٱلْبَارِئُُ","The Originator"));
        arrayList.add(new AsmaulHusna("ٱلْمُصَوِّرُ","The Fashioner"));
        arrayList.add(new AsmaulHusna("ٱلْغَفَّارُ","The All- and Oft-Forgiving"));
        arrayList.add(new AsmaulHusna("ٱلْقَهَّارُ","The Subduer, The Ever-Dominating"));
        arrayList.add(new AsmaulHusna("ٱلْوَهَّابُ","The Giver of Gifts"));
        arrayList.add(new AsmaulHusna("ٱلْرَّزَّاقُُ","The Provider"));
        arrayList.add(new AsmaulHusna("ٱلْفَتَّاحُ","The Opener, The Judge"));
        arrayList.add(new AsmaulHusna("ٱلْعَلِيمُُ","The All-Knowing, The Omniscient"));
        arrayList.add(new AsmaulHusna("ٱلْقَابِضُ","The Withholder"));
        arrayList.add(new AsmaulHusna("ٱلْبَاسِطُُ","The Extender"));
        arrayList.add(new AsmaulHusna("ٱلْخَافِضُ","The Reducer, The Abaser"));
        arrayList.add(new AsmaulHusna("ٱلْرَّافِعُ","The Exalter, The Elevator"));
        arrayList.add(new AsmaulHusna("ٱلْمُعِزُّ","The Honourer, The Bestower"));
        arrayList.add(new AsmaulHusna("ٱلْمُذِلُّ","The Dishonourer, The Humiliator"));
        arrayList.add(new AsmaulHusna("ٱلْسَّمِيعُ","The All-Hearing"));
        arrayList.add(new AsmaulHusna("ٱلْبَصِيرُ","The All-Seeing"));
        arrayList.add(new AsmaulHusna("ٱلْحَكَمُ","The Judge, The Giver of Justice"));
        arrayList.add(new AsmaulHusna("ٱلْعَدْلُُ","The Utterly Just"));
        arrayList.add(new AsmaulHusna("ٱلْلَّطِيفُُ","The Subtle One, The Most Gentle"));
        arrayList.add(new AsmaulHusna("ٱلْخَبِيرُ","The Acquainted, the All-Aware"));
        arrayList.add(new AsmaulHusna("ٱلْحَلِيمُ","The Most Forbearing"));
        arrayList.add(new AsmaulHusna("ٱلْعَظِيمُُ","The Magnificent, The Supreme"));
        arrayList.add(new AsmaulHusna("ٱلْغَفُورُُ","The Forgiving, The Exceedingly Forgiving"));
        arrayList.add(new AsmaulHusna("ٱلْشَّكُورُ","The Most Appreciative"));
        arrayList.add(new AsmaulHusna("ٱلْعَلِيُُّ","The Most High, The Exalted"));
        arrayList.add(new AsmaulHusna("ٱلْكَبِيرُ","The Greatest, The Most Grand"));
        arrayList.add(new AsmaulHusna("ٱلْحَفِيظُ","The Preserver, The All-Heedful and All-Protecting"));
        arrayList.add(new AsmaulHusna("ٱلْمُقِيتُُ","The Sustainer"));
        arrayList.add(new AsmaulHusna("ٱلْحَسِيبُ","The Reckoner, The Sufficient"));
        arrayList.add(new AsmaulHusna("ٱلْجَلِيلُ","The Majestic"));
        arrayList.add(new AsmaulHusna("ٱلْكَرِيمُ","The Most Generous, The Most Esteemed"));
        arrayList.add(new AsmaulHusna("ٱلْرَّقِيبُ","The Watchful"));
        arrayList.add(new AsmaulHusna("ٱلْمُجِيبُُ","The Responsive One"));
        arrayList.add(new AsmaulHusna("ٱلْوَاسِعُ","The All-Encompassing, the Boundless"));
        arrayList.add(new AsmaulHusna("ٱلْحَكِيمُ","The All-Wise"));
        arrayList.add(new AsmaulHusna("ٱلْوَدُودُُ","The Most Loving"));
        arrayList.add(new AsmaulHusna("ٱلْمَجِيدُُ","The Glorious, The Most Honorable"));
        arrayList.add(new AsmaulHusna("ٱلْبَاعِثُُ","The Resurrector, The Raiser of the Dead"));
        arrayList.add(new AsmaulHusna("ٱلْشَّهِيدُ","The All- and Ever Witnessing"));
        arrayList.add(new AsmaulHusna("ٱلْحَقُّ","The Absolute Truth"));
        arrayList.add(new AsmaulHusna("ٱلْوَكِيلُ","The Trustee, The Disposer of Affairs"));
        arrayList.add(new AsmaulHusna("ٱلْقَوِيُُّ","The All-Strong"));
        arrayList.add(new AsmaulHusna("ٱلْمَتِينُُ","The Firm, The Steadfast"));
        arrayList.add(new AsmaulHusna("ٱلْوَلِيُّ","The Protecting Associate"));
        arrayList.add(new AsmaulHusna("ٱلْحَمِيدُ","The Praiseworthy"));
        arrayList.add(new AsmaulHusna("ٱلْمُحْصِيُ","The All-Enumerating, The Counter"));
        arrayList.add(new AsmaulHusna("ٱلْمُبْدِئُ","The Originator, The Initiator"));
        arrayList.add(new AsmaulHusna("ٱلْمُعِيدُ","The Restorer, The Reinstater"));
        arrayList.add(new AsmaulHusna("ٱلْمُحْيِى","The Giver of Life"));
        arrayList.add(new AsmaulHusna("ٱلْمُمِيتُ","The Bringer of Death, the Destroyer"));
        arrayList.add(new AsmaulHusna("ٱلْحَىُّ","The Ever-Living"));
        arrayList.add(new AsmaulHusna("ٱلْقَيُّومُ","The Sustainer, The Self-Subsisting"));
        arrayList.add(new AsmaulHusna("ٱلْوَاجِدُ","The Perceiver"));
        arrayList.add(new AsmaulHusna("ٱلْمَاجِدُ","The Illustrious, the Magnificent"));
        arrayList.add(new AsmaulHusna("ٱلْوَاحِدُ","The One"));
        arrayList.add(new AsmaulHusna("ٱلْأَحَد","The Unique, The Only One"));
        arrayList.add(new AsmaulHusna("ٱلْصَّمَدُ","The Eternal, Satisfier of Needs"));
        arrayList.add(new AsmaulHusna("ٱلْقَادِرُ","The Capable, The Powerful"));
        arrayList.add(new AsmaulHusna("ٱلْمُقْتَدِرُ","The Omnipotent"));
        arrayList.add(new AsmaulHusna("ٱلْمُقَدِّمُ","The Expediter, The Promoter"));
        arrayList.add(new AsmaulHusna("ٱلْمُؤَخِّرُ","The Delayer, the Retarder"));
        arrayList.add(new AsmaulHusna("ٱلأَوَّلُ","The First"));
        arrayList.add(new AsmaulHusna("ٱلْآخِرُ","The Last"));
        arrayList.add(new AsmaulHusna("ٱلْظَّاهِرُ","The Manifest"));
        arrayList.add(new AsmaulHusna("ٱلْبَاطِنُ","The Hidden One, Knower of the Hidden"));
        arrayList.add(new AsmaulHusna("ٱلْوَالِي","The Governor, The Patron"));
        arrayList.add(new AsmaulHusna("ٱلْمُتَعَالِي","The Self Exalted"));
        arrayList.add(new AsmaulHusna("ٱلْبَرُّ","The Source of Goodness, the Kind Benefactor"));
        arrayList.add(new AsmaulHusna("ٱلْتَّوَّابُ","The Ever-Pardoning, The Relenting"));
        arrayList.add(new AsmaulHusna("ٱلْمُنْتَقِمُ","The Avenger"));
        arrayList.add(new AsmaulHusna("ٱلْعَفُوُّ","The Pardoner"));
        arrayList.add(new AsmaulHusna("ٱلْرَّؤُفُ","The Most Kind"));
        arrayList.add(new AsmaulHusna("مَالِكُ ٱلْمُلْكُ","Master of the Kingdom, Owner of the Dominion"));
        arrayList.add(new AsmaulHusna("ذُو ٱلْجَلَالِ وَٱلْإِكْرَامُ","Possessor of Glory and Honour, Lord of Majesty and Generosity"));
        arrayList.add(new AsmaulHusna("ٱلْمُقْسِطُ","The Equitable, the Requiter"));
        arrayList.add(new AsmaulHusna("ٱلْجَامِعُ","The Gatherer, the Uniter"));
        arrayList.add(new AsmaulHusna("ٱلْغَنيُّ","The Self-Sufficient, The Wealthy"));
        arrayList.add(new AsmaulHusna("ٱلْمُغْنِيُّ","The Enricher"));
        arrayList.add(new AsmaulHusna("ٱلْمَانِعُ","The Withholder"));
        arrayList.add(new AsmaulHusna("ٱلْضَّارُ","The Distresser"));
        arrayList.add(new AsmaulHusna("ٱلْنَّافِعُ","The Propitious, the Benefactor"));
        arrayList.add(new AsmaulHusna("ٱلْنُّورُ","The Light, The Illuminator"));
        arrayList.add(new AsmaulHusna("ٱلْهَادِي","The Guide"));
        arrayList.add(new AsmaulHusna("ٱلْبَدِيعُ","The Incomparable Originator"));
        arrayList.add(new AsmaulHusna("ٱلْبَاقِي","The Ever-Surviving, The Everlasting"));
        arrayList.add(new AsmaulHusna("ٱلْوَارِثُ","The Inheritor, The Heir"));
        arrayList.add(new AsmaulHusna("ٱلْرَّشِيدُ","The Guide, Infallible Teacher"));
        arrayList.add(new AsmaulHusna("ٱلْصَّبُورُ","The Forbearing, The Patient"));






        viewPager2Adapter = new ViewPager2Adapter(arrayList, getApplicationContext());
        viewPager2.setAdapter(viewPager2Adapter);

        viewPager2.setOffscreenPageLimit(1);
        viewPager2.getChildAt(0).setLayoutParams(new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                super.onPageScrolled(position, positionOffset, positionOffsetPixels);
            }

            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {
                super.onPageScrollStateChanged(state);
            }
        });


    }
}