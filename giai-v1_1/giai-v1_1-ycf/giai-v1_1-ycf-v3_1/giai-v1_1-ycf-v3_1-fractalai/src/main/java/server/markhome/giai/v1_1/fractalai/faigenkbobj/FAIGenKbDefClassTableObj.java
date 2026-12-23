/*
 *	server.markhome.giai.v1_1.ycf.v3_1.faikb.faikb - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 3.1 Custom Fractal Artificial Intelligence Services
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI 1.1 Yorkton Code Fractal 3.1 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients. Otherwise, this is a refactoring of the 2.13 code base.
 *	When this version runs successfully and is ready to take over, the old 2.13 code base will be decommissioned.
 *
 *	The initial refactoring and rework of the old CFCore code sees it becoming the fractalai module, with all of the member classes predictably using "FAI" in their
 *	names to distinguish themselves from other code modules when in use by programmers and system implementations base on the new services available.  Only the essence
 *	of CFCore will remain in the logic of how Contexts are constructed in nested call stacks of ScopeDef references and relies on the combination of the name, the table
 *	interface of the current GenDef, and the table interface of the scoping ScopeDef to search for matching invocation candidates during processing of the system.  This
 *	core code will see a bit of modification with the use of an "expects" feature for the GenItem implementations that specify what kind of GenRule is expected by the item
 *	and how to process that particular type of GenItem when encountered.  This in turn will be used to implement a revisioning of the "switch" operative that filters the
 *	candidates found by the possible supported expects clauses, complaining if none of the expects clauses matches the data, and using the expects handler for that
 *	category of information to process the expansion of the switch operative. As the expansion is itself a compiled GelItem or GelItemSequence, it can implement whatever
 *	logic you like. I'm thinking of a highly specialized type of switch statement in the future GEL syntax:
 *
 *		switch Verb case ValueOrNameOfVerbToEvaluate minconfidence m maxcondidence x VerbToFire [case ...] [default VerbToFire]
 *
 *	Similarly, the other common GEL expansion constructs will be enhanced with confidence evaluation:
 *
 *		reference minconfidence m maxconfidence x EvalReferenceVerb nonoverlapping-minconfidence m2 nonoverlapping-maxconfidence x2 EvalReferenceVerb2 [default EvalReferenceVerbDefault]
 *
 *	Generally embedded confidence specifications on individual rules will evaluate the confidence of the current GenDef as specified by the confidence evaluation
 *	specifications for the GenDef in the system. If there is a confidence calculation specified for the rule itself, that value is considered when deciding which
 *	case(s) to fire, and if not, the default confidence calculations for the GenDef's Oid are evaluated to decide which case(s) to fire. Note that at least one of
 *	minconfidence and maxconfidence must be specified in all cases, that minconfidence must be less than or equal to maxconfidence, and that the system groups the
 *	confidence cases by minconfidence, sub-sorted by maxconfidence, and evaluates any qualified expansion firings in that sequence of operation. There is no longer
 *	going to be a presumption of only firing one expansion in response to a rule being triggered.  Personally, I think this is the most powerful Guided Intelligence
 *	Architecture Implementation feature to ever be added since the concept of CFCore was initially proven viable, and, once suitably tuned, highly performant.
 *
 *		minconfidence m maxconfidence x VerbToFire nonoverlapping-minconfidence m2 nonoverlapping-maxconfidence x2 VerbToFire2 [default VerbToFireDefault]
 *
 *	GiAI 1.1 Yorkton Code Fractal 3.1 Custom Fractal Artificial Intelligence Services is an "ethical" project because all of the source code requires that users, developers,
 *	integrators, or distributors of any kind that rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme
 *	Court of Canada, usually through Canadian Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court
 *	interpretations, it provides solid guarantees of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make
 *	political and religious choices as you see fit, and to expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody
 *	who is in Canada that is a Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the
 *	GiAI Ethical licenses DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights.
 *	Human Rights are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada or elsewhere.
 *
 *	No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
 *	Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
 *	nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
 *	happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
 *	Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
 *	Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
 *	business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
 *	direct employees of the organization may even use the resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
 *	the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
 *	organizational or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
 *	granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
 *	and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
 *	granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
 *	service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
 *	the terms of the license have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
 *	Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
 *	driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	You may obtain copies of the Apache License URL if copies have not been included with this source code module:
 *
 *	    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mail:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-Library-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v3_1.faikb.faikb;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkb.*;

public class CFGenKbDefClassTableObj
	implements ICFGenKbDefClassTableObj
{
	protected ICFGenKbSchemaObj schema;
	private Map<CFGenKbDefClassPKey, ICFGenKbDefClassObj> members;
	private Map<CFGenKbDefClassPKey, ICFGenKbDefClassObj> allDefClass;
	private Map< CFGenKbDefClassByNameIdxKey,
		ICFGenKbDefClassObj > indexByNameIdx;
	private Map< CFGenKbDefClassByBaseIdxKey,
		Map<CFGenKbDefClassPKey, ICFGenKbDefClassObj > > indexByBaseIdx;
	public static String TABLE_NAME = "DefClass";
	public static String TABLE_DBNAME = "kbdefclass";

	public CFGenKbDefClassTableObj() {
		schema = null;
		members = new HashMap<CFGenKbDefClassPKey, ICFGenKbDefClassObj>();
		allDefClass = null;
		indexByNameIdx = null;
		indexByBaseIdx = null;
	}

	public CFGenKbDefClassTableObj( ICFGenKbSchemaObj argSchema ) {
		schema = (ICFGenKbSchemaObj)argSchema;
		members = new HashMap<CFGenKbDefClassPKey, ICFGenKbDefClassObj>();
		allDefClass = null;
		indexByNameIdx = null;
		indexByBaseIdx = null;
	}

	public ICFGenKbSchemaObj getSchema() {
		return( schema );
	}

	public void setSchema( ICFGenKbSchemaObj value ) {
		schema = (ICFGenKbSchemaObj)value;
	}

	public String getTableName() {
		return( TABLE_NAME );
	}

	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	public Class getObjQualifyingClass() {
		return( null );
	}


	public void minimizeMemory() {
		allDefClass = null;
		indexByNameIdx = null;
		indexByBaseIdx = null;
		List<ICFGenKbDefClassObj> toForget = new LinkedList<ICFGenKbDefClassObj>();
		ICFGenKbDefClassObj cur = null;
		Iterator<ICFGenKbDefClassObj> iter = members.values().iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			toForget.add( cur );
		}
		iter = toForget.iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			cur.forget();
		}
	}
	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	CFGenKbDefClassObj.
	 */
	public ICFGenKbDefClassObj newInstance() {
		ICFGenKbDefClassObj inst = new CFGenKbDefClassObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	CFGenKbDefClassObj.
	 */
	public ICFGenKbDefClassEditObj newEditInstance( ICFGenKbDefClassObj orig ) {
		ICFGenKbDefClassEditObj edit = new CFGenKbDefClassEditObj( orig );
		return( edit );
	}

	public ICFGenKbDefClassObj realiseDefClass( ICFGenKbDefClassObj Obj ) {
		ICFGenKbDefClassObj obj = Obj;
		CFGenKbDefClassPKey pkey = obj.getPKey();
		ICFGenKbDefClassObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			ICFGenKbDefClassObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByNameIdx != null ) {
				CFGenKbDefClassByNameIdxKey keyNameIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.remove( keyNameIdx );
			}

			if( indexByBaseIdx != null ) {
				CFGenKbDefClassByBaseIdxKey keyBaseIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newBaseIdxKey();
				keyBaseIdx.setOptionalBaseId( keepObj.getOptionalBaseId() );
				Map<CFGenKbDefClassPKey, ICFGenKbDefClassObj > mapBaseIdx = indexByBaseIdx.get( keyBaseIdx );
				if( mapBaseIdx != null ) {
					mapBaseIdx.remove( keepObj.getPKey() );
					if( mapBaseIdx.size() <= 0 ) {
						indexByBaseIdx.remove( keyBaseIdx );
					}
				}
			}

			keepObj.setBuff( Obj.getBuff() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByNameIdx != null ) {
				CFGenKbDefClassByNameIdxKey keyNameIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( indexByBaseIdx != null ) {
				CFGenKbDefClassByBaseIdxKey keyBaseIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newBaseIdxKey();
				keyBaseIdx.setOptionalBaseId( keepObj.getOptionalBaseId() );
				Map<CFGenKbDefClassPKey, ICFGenKbDefClassObj > mapBaseIdx = indexByBaseIdx.get( keyBaseIdx );
				if( mapBaseIdx != null ) {
					mapBaseIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allDefClass != null ) {
				allDefClass.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allDefClass != null ) {
				allDefClass.put( keepObj.getPKey(), keepObj );
			}

			if( indexByNameIdx != null ) {
				CFGenKbDefClassByNameIdxKey keyNameIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( indexByBaseIdx != null ) {
				CFGenKbDefClassByBaseIdxKey keyBaseIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newBaseIdxKey();
				keyBaseIdx.setOptionalBaseId( keepObj.getOptionalBaseId() );
				Map<CFGenKbDefClassPKey, ICFGenKbDefClassObj > mapBaseIdx = indexByBaseIdx.get( keyBaseIdx );
				if( mapBaseIdx != null ) {
					mapBaseIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	public ICFGenKbDefClassObj createDefClass( ICFGenKbDefClassObj Obj ) {
		ICFGenKbDefClassObj obj = Obj;
		CFGenKbDefClassBuff buff = obj.getDefClassBuff();
		((ICFGenKbSchema)schema.getBackingStore()).getTableDefClass().createDefClass(
			schema.getAuthorization(),
			buff );
		obj.copyBuffToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	public ICFGenKbDefClassObj readDefClass( CFGenKbDefClassPKey pkey ) {
		return( readDefClass( pkey, false ) );
	}

	public ICFGenKbDefClassObj readDefClass( CFGenKbDefClassPKey pkey, boolean forceRead ) {
		ICFGenKbDefClassObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			CFGenKbDefClassBuff readBuff = ((ICFGenKbSchema)schema.getBackingStore()).getTableDefClass().readDerivedByIdIdx( schema.getAuthorization(),
				pkey.getRequiredId() );
			if( readBuff != null ) {
				obj = schema.getDefClassTableObj().newInstance();
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newPKey() );
				obj.setBuff( readBuff );
				obj = (ICFGenKbDefClassObj)obj.realise();
			}
		}
		return( obj );
	}

	public ICFGenKbDefClassObj readCachedDefClass( CFGenKbDefClassPKey pkey ) {
		ICFGenKbDefClassObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	public void reallyDeepDisposeDefClass( ICFGenKbDefClassObj obj )
	{
		final String S_ProcName = "CFGenKbDefClassTableObj.reallyDeepDisposeDefClass() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		CFGenKbDefClassPKey pkey = obj.getPKey();
		ICFGenKbDefClassObj existing = readCachedDefClass( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		CFGenKbDefClassByNameIdxKey keyNameIdx = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		CFGenKbDefClassByBaseIdxKey keyBaseIdx = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newBaseIdxKey();
		keyBaseIdx.setOptionalBaseId( existing.getOptionalBaseId() );



		if( indexByNameIdx != null ) {
			indexByNameIdx.remove( keyNameIdx );
		}

		if( indexByBaseIdx != null ) {
			if( indexByBaseIdx.containsKey( keyBaseIdx ) ) {
				indexByBaseIdx.get( keyBaseIdx ).remove( pkey );
				if( indexByBaseIdx.get( keyBaseIdx ).size() <= 0 ) {
					indexByBaseIdx.remove( keyBaseIdx );
				}
			}
		}


	}
	public void deepDisposeDefClass( CFGenKbDefClassPKey pkey ) {
		ICFGenKbDefClassObj obj = readCachedDefClass( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	public ICFGenKbDefClassObj lockDefClass( CFGenKbDefClassPKey pkey ) {
		ICFGenKbDefClassObj locked = null;
		CFGenKbDefClassBuff lockBuff = ((ICFGenKbSchema)schema.getBackingStore()).getTableDefClass().lockDerived( schema.getAuthorization(), pkey );
		if( lockBuff != null ) {
				locked = schema.getDefClassTableObj().newInstance();
			locked.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newPKey() );
			locked.setBuff( lockBuff );
			locked = (ICFGenKbDefClassObj)locked.realise();
		}
		else {
			throw new CFLibCollisionDetectedException( getClass(), "lockDefClass", pkey );
		}
		return( locked );
	}

	public List<ICFGenKbDefClassObj> readAllDefClass() {
		return( readAllDefClass( false ) );
	}

	public List<ICFGenKbDefClassObj> readAllDefClass( boolean forceRead ) {
		final String S_ProcName = "readAllDefClass";
		if( ( allDefClass == null ) || forceRead ) {
			Map<CFGenKbDefClassPKey, ICFGenKbDefClassObj> map = new HashMap<CFGenKbDefClassPKey,ICFGenKbDefClassObj>();
			allDefClass = map;
			CFGenKbDefClassBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableDefClass().readAllDerived( schema.getAuthorization() );
			CFGenKbDefClassBuff buff;
			ICFGenKbDefClassObj obj;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = newInstance();
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newPKey() );
				obj.setBuff( buff );
				ICFGenKbDefClassObj realised = (ICFGenKbDefClassObj)obj.realise();
			}
		}
		int len = allDefClass.size();
		ICFGenKbDefClassObj arr[] = new ICFGenKbDefClassObj[len];
		Iterator<ICFGenKbDefClassObj> valIter = allDefClass.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFGenKbDefClassObj> arrayList = new ArrayList<ICFGenKbDefClassObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbDefClassObj> cmp = new Comparator<ICFGenKbDefClassObj>() {
			public int compare( ICFGenKbDefClassObj lhs, ICFGenKbDefClassObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFGenKbDefClassPKey lhsPKey = lhs.getPKey();
					CFGenKbDefClassPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbDefClassObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFGenKbDefClassObj> readCachedAllDefClass() {
		final String S_ProcName = "readCachedAllDefClass";
		ArrayList<ICFGenKbDefClassObj> arrayList = new ArrayList<ICFGenKbDefClassObj>();
		if( allDefClass != null ) {
			int len = allDefClass.size();
			ICFGenKbDefClassObj arr[] = new ICFGenKbDefClassObj[len];
			Iterator<ICFGenKbDefClassObj> valIter = allDefClass.values().iterator();
			int idx = 0;
			while( ( idx < len ) && valIter.hasNext() ) {
				arr[idx++] = valIter.next();
			}
			if( idx < len ) {
				throw new CFLibArgumentUnderflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
			}
			else if( valIter.hasNext() ) {
				throw new CFLibArgumentOverflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
			}
			for( idx = 0; idx < len; idx ++ ) {
				arrayList.add( arr[idx] );
			}
		}
		Comparator<ICFGenKbDefClassObj> cmp = new Comparator<ICFGenKbDefClassObj>() {
			public int compare( ICFGenKbDefClassObj lhs, ICFGenKbDefClassObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFGenKbDefClassPKey lhsPKey = lhs.getPKey();
					CFGenKbDefClassPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public ICFGenKbDefClassObj readDefClassByIdIdx( short Id )
	{
		return( readDefClassByIdIdx( Id,
			false ) );
	}

	public ICFGenKbDefClassObj readDefClassByIdIdx( short Id, boolean forceRead )
	{
		CFGenKbDefClassPKey pkey = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newPKey();
		pkey.setRequiredId( Id );
		ICFGenKbDefClassObj obj = readDefClass( pkey, forceRead );
		return( obj );
	}

	public ICFGenKbDefClassObj readDefClassByNameIdx( String Name )
	{
		return( readDefClassByNameIdx( Name,
			false ) );
	}

	public ICFGenKbDefClassObj readDefClassByNameIdx( String Name, boolean forceRead )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< CFGenKbDefClassByNameIdxKey,
				ICFGenKbDefClassObj >();
		}
		CFGenKbDefClassByNameIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newNameIdxKey();
		key.setRequiredName( Name );
		ICFGenKbDefClassObj obj = null;
		if( ( ! forceRead ) && indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
		}
		else {
			CFGenKbDefClassBuff buff = ((ICFGenKbSchema)schema.getBackingStore()).getTableDefClass().readDerivedByNameIdx( schema.getAuthorization(),
				Name );
			if( buff != null ) {
				obj = schema.getDefClassTableObj().newInstance();
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newPKey() );
				obj.setBuff( buff );
				obj = (ICFGenKbDefClassObj)obj.realise();
			}
		}
		return( obj );
	}

	public List<ICFGenKbDefClassObj> readDefClassByBaseIdx( Short BaseId )
	{
		return( readDefClassByBaseIdx( BaseId,
			false ) );
	}

	public List<ICFGenKbDefClassObj> readDefClassByBaseIdx( Short BaseId,
		boolean forceRead )
	{
		final String S_ProcName = "readDefClassByBaseIdx";
		CFGenKbDefClassByBaseIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newBaseIdxKey();
		key.setOptionalBaseId( BaseId );
		Map<CFGenKbDefClassPKey, ICFGenKbDefClassObj> dict;
		if( indexByBaseIdx == null ) {
			indexByBaseIdx = new HashMap< CFGenKbDefClassByBaseIdxKey,
				Map< CFGenKbDefClassPKey, ICFGenKbDefClassObj > >();
		}
		if( ( ! forceRead ) && indexByBaseIdx.containsKey( key ) ) {
			dict = indexByBaseIdx.get( key );
		}
		else {
			dict = new HashMap<CFGenKbDefClassPKey, ICFGenKbDefClassObj>();
			ICFGenKbDefClassObj obj;
			CFGenKbDefClassBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableDefClass().readDerivedByBaseIdx( schema.getAuthorization(),
				BaseId );
			CFGenKbDefClassBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getDefClassTableObj().newInstance();
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newPKey() );
				obj.setBuff( buff );
				ICFGenKbDefClassObj realised = (ICFGenKbDefClassObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByBaseIdx.put( key, dict );
		}
		int len = dict.size();
		ICFGenKbDefClassObj arr[] = new ICFGenKbDefClassObj[len];
		Iterator<ICFGenKbDefClassObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFGenKbDefClassObj> arrayList = new ArrayList<ICFGenKbDefClassObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbDefClassObj> cmp = new Comparator<ICFGenKbDefClassObj>() {
			public int compare( ICFGenKbDefClassObj lhs, ICFGenKbDefClassObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFGenKbDefClassPKey lhsPKey = lhs.getPKey();
					CFGenKbDefClassPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbDefClassObj> sortedList = arrayList;
		return( sortedList );
	}

	public ICFGenKbDefClassObj readCachedDefClassByIdIdx( short Id )
	{
		ICFGenKbDefClassObj obj = null;
		CFGenKbDefClassPKey pkey = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newPKey();
		pkey.setRequiredId( Id );
		obj = readCachedDefClass( pkey );
		return( obj );
	}

	public ICFGenKbDefClassObj readCachedDefClassByNameIdx( String Name )
	{
		ICFGenKbDefClassObj obj = null;
		CFGenKbDefClassByNameIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newNameIdxKey();
		key.setRequiredName( Name );
		if( indexByNameIdx != null ) {
			if( indexByNameIdx.containsKey( key ) ) {
				obj = indexByNameIdx.get( key );
			}
			else {
				Iterator<ICFGenKbDefClassObj> valIter = members.values().iterator();
				while( ( obj == null ) && valIter.hasNext() ) {
					obj = valIter.next();
					if( obj != null ) {
						if( obj.getBuff().compareTo( key ) != 0 ) {
							obj = null;
						}
					}
				}
			}
		}
		else {
			Iterator<ICFGenKbDefClassObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) != 0 ) {
						obj = null;
					}
				}
			}
		}
		return( obj );
	}

	public List<ICFGenKbDefClassObj> readCachedDefClassByBaseIdx( Short BaseId )
	{
		final String S_ProcName = "readCachedDefClassByBaseIdx";
		CFGenKbDefClassByBaseIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newBaseIdxKey();
		key.setOptionalBaseId( BaseId );
		ArrayList<ICFGenKbDefClassObj> arrayList = new ArrayList<ICFGenKbDefClassObj>();
		if( indexByBaseIdx != null ) {
			Map<CFGenKbDefClassPKey, ICFGenKbDefClassObj> dict;
			if( indexByBaseIdx.containsKey( key ) ) {
				dict = indexByBaseIdx.get( key );
				int len = dict.size();
				ICFGenKbDefClassObj arr[] = new ICFGenKbDefClassObj[len];
				Iterator<ICFGenKbDefClassObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFLibArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFLibArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			ICFGenKbDefClassObj obj;
			Iterator<ICFGenKbDefClassObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFGenKbDefClassObj> cmp = new Comparator<ICFGenKbDefClassObj>() {
			public int compare( ICFGenKbDefClassObj lhs, ICFGenKbDefClassObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFGenKbDefClassPKey lhsPKey = lhs.getPKey();
					CFGenKbDefClassPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public void deepDisposeDefClassByIdIdx( short Id )
	{
		ICFGenKbDefClassObj obj = readCachedDefClassByIdIdx( Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	public void deepDisposeDefClassByNameIdx( String Name )
	{
		ICFGenKbDefClassObj obj = readCachedDefClassByNameIdx( Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	public void deepDisposeDefClassByBaseIdx( Short BaseId )
	{
		final String S_ProcName = "deepDisposeDefClassByBaseIdx";
		ICFGenKbDefClassObj obj;
		List<ICFGenKbDefClassObj> arrayList = readCachedDefClassByBaseIdx( BaseId );
		if( arrayList != null )  {
			Iterator<ICFGenKbDefClassObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public ICFGenKbDefClassObj updateDefClass( ICFGenKbDefClassObj Obj ) {
		ICFGenKbDefClassObj obj = Obj;
		((ICFGenKbSchema)schema.getBackingStore()).getTableDefClass().updateDefClass( schema.getAuthorization(),
			Obj.getDefClassBuff() );
		obj = (ICFGenKbDefClassObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	public void deleteDefClass( ICFGenKbDefClassObj Obj ) {
		ICFGenKbDefClassObj obj = Obj;
		((ICFGenKbSchema)schema.getBackingStore()).getTableDefClass().deleteDefClass( schema.getAuthorization(),
			obj.getDefClassBuff() );
		Obj.forget();
	}

	public void deleteDefClassByIdIdx( short Id )
	{
		CFGenKbDefClassPKey pkey = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newPKey();
		pkey.setRequiredId( Id );
		ICFGenKbDefClassObj obj = readDefClass( pkey );
		if( obj != null ) {
			ICFGenKbDefClassEditObj editObj = (ICFGenKbDefClassEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (ICFGenKbDefClassEditObj)obj.beginEdit();
				if( editObj != null ) {
					editStarted = true;
				}
				else {
					editStarted = false;
				}
			}
			else {
				editStarted = false;
			}
			if( editObj != null ) {
				editObj.deleteInstance();
				if( editStarted ) {
					editObj.endEdit();
				}
			}
			obj.forget();
		}
		deepDisposeDefClassByIdIdx( Id );
	}

	public void deleteDefClassByNameIdx( String Name )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< CFGenKbDefClassByNameIdxKey,
				ICFGenKbDefClassObj >();
		}
		CFGenKbDefClassByNameIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newNameIdxKey();
		key.setRequiredName( Name );
		ICFGenKbDefClassObj obj = null;
		if( indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
			((ICFGenKbSchema)schema.getBackingStore()).getTableDefClass().deleteDefClassByNameIdx( schema.getAuthorization(),
				Name );
			obj.forget();
		}
		else {
			((ICFGenKbSchema)schema.getBackingStore()).getTableDefClass().deleteDefClassByNameIdx( schema.getAuthorization(),
				Name );
		}
		deepDisposeDefClassByNameIdx( Name );
	}

	public void deleteDefClassByBaseIdx( Short BaseId )
	{
		CFGenKbDefClassByBaseIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryDefClass().newBaseIdxKey();
		key.setOptionalBaseId( BaseId );
		if( indexByBaseIdx == null ) {
			indexByBaseIdx = new HashMap< CFGenKbDefClassByBaseIdxKey,
				Map< CFGenKbDefClassPKey, ICFGenKbDefClassObj > >();
		}
		if( indexByBaseIdx.containsKey( key ) ) {
			Map<CFGenKbDefClassPKey, ICFGenKbDefClassObj> dict = indexByBaseIdx.get( key );
			((ICFGenKbSchema)schema.getBackingStore()).getTableDefClass().deleteDefClassByBaseIdx( schema.getAuthorization(),
				BaseId );
			Iterator<ICFGenKbDefClassObj> iter = dict.values().iterator();
			ICFGenKbDefClassObj obj;
			List<ICFGenKbDefClassObj> toForget = new LinkedList<ICFGenKbDefClassObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByBaseIdx.remove( key );
		}
		else {
			((ICFGenKbSchema)schema.getBackingStore()).getTableDefClass().deleteDefClassByBaseIdx( schema.getAuthorization(),
				BaseId );
		}
		deepDisposeDefClassByBaseIdx( BaseId );
	}
}fcgenkbobj;
