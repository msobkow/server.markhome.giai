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

public class CFGenKbSysClusterTableObj
	implements ICFGenKbSysClusterTableObj
{
	protected ICFGenKbSchemaObj schema;
	private Map<CFGenKbSysClusterPKey, ICFGenKbSysClusterObj> members;
	private Map<CFGenKbSysClusterPKey, ICFGenKbSysClusterObj> allSysCluster;
	private Map< CFGenKbSysClusterByClusterIdxKey,
		Map<CFGenKbSysClusterPKey, ICFGenKbSysClusterObj > > indexByClusterIdx;
	public static String TABLE_NAME = "SysCluster";
	public static String TABLE_DBNAME = "sysclus";

	public CFGenKbSysClusterTableObj() {
		schema = null;
		members = new HashMap<CFGenKbSysClusterPKey, ICFGenKbSysClusterObj>();
		allSysCluster = null;
		indexByClusterIdx = null;
	}

	public CFGenKbSysClusterTableObj( ICFGenKbSchemaObj argSchema ) {
		schema = (ICFGenKbSchemaObj)argSchema;
		members = new HashMap<CFGenKbSysClusterPKey, ICFGenKbSysClusterObj>();
		allSysCluster = null;
		indexByClusterIdx = null;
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
		allSysCluster = null;
		indexByClusterIdx = null;
		List<ICFGenKbSysClusterObj> toForget = new LinkedList<ICFGenKbSysClusterObj>();
		ICFGenKbSysClusterObj cur = null;
		Iterator<ICFGenKbSysClusterObj> iter = members.values().iterator();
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
	 *	CFGenKbSysClusterObj.
	 */
	public ICFGenKbSysClusterObj newInstance() {
		ICFGenKbSysClusterObj inst = new CFGenKbSysClusterObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	CFGenKbSysClusterObj.
	 */
	public ICFGenKbSysClusterEditObj newEditInstance( ICFGenKbSysClusterObj orig ) {
		ICFGenKbSysClusterEditObj edit = new CFGenKbSysClusterEditObj( orig );
		return( edit );
	}

	public ICFGenKbSysClusterObj realiseSysCluster( ICFGenKbSysClusterObj Obj ) {
		ICFGenKbSysClusterObj obj = Obj;
		CFGenKbSysClusterPKey pkey = obj.getPKey();
		ICFGenKbSysClusterObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			ICFGenKbSysClusterObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByClusterIdx != null ) {
				CFGenKbSysClusterByClusterIdxKey keyClusterIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactorySysCluster().newClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<CFGenKbSysClusterPKey, ICFGenKbSysClusterObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.remove( keepObj.getPKey() );
					if( mapClusterIdx.size() <= 0 ) {
						indexByClusterIdx.remove( keyClusterIdx );
					}
				}
			}

			keepObj.setBuff( Obj.getBuff() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByClusterIdx != null ) {
				CFGenKbSysClusterByClusterIdxKey keyClusterIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactorySysCluster().newClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<CFGenKbSysClusterPKey, ICFGenKbSysClusterObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allSysCluster != null ) {
				allSysCluster.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allSysCluster != null ) {
				allSysCluster.put( keepObj.getPKey(), keepObj );
			}

			if( indexByClusterIdx != null ) {
				CFGenKbSysClusterByClusterIdxKey keyClusterIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactorySysCluster().newClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<CFGenKbSysClusterPKey, ICFGenKbSysClusterObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	public ICFGenKbSysClusterObj createSysCluster( ICFGenKbSysClusterObj Obj ) {
		ICFGenKbSysClusterObj obj = Obj;
		CFGenKbSysClusterBuff buff = obj.getSysClusterBuff();
		((ICFGenKbSchema)schema.getBackingStore()).getTableSysCluster().createSysCluster(
			schema.getAuthorization(),
			buff );
		obj.copyBuffToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	public ICFGenKbSysClusterObj readSysCluster( CFGenKbSysClusterPKey pkey ) {
		return( readSysCluster( pkey, false ) );
	}

	public ICFGenKbSysClusterObj readSysCluster( CFGenKbSysClusterPKey pkey, boolean forceRead ) {
		ICFGenKbSysClusterObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			CFGenKbSysClusterBuff readBuff = ((ICFGenKbSchema)schema.getBackingStore()).getTableSysCluster().readDerivedByIdIdx( schema.getAuthorization(),
				pkey.getRequiredSingletonId() );
			if( readBuff != null ) {
				obj = schema.getSysClusterTableObj().newInstance();
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactorySysCluster().newPKey() );
				obj.setBuff( readBuff );
				obj = (ICFGenKbSysClusterObj)obj.realise();
			}
		}
		return( obj );
	}

	public ICFGenKbSysClusterObj readCachedSysCluster( CFGenKbSysClusterPKey pkey ) {
		ICFGenKbSysClusterObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	public void reallyDeepDisposeSysCluster( ICFGenKbSysClusterObj obj )
	{
		final String S_ProcName = "CFGenKbSysClusterTableObj.reallyDeepDisposeSysCluster() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		CFGenKbSysClusterPKey pkey = obj.getPKey();
		ICFGenKbSysClusterObj existing = readCachedSysCluster( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		CFGenKbSysClusterByClusterIdxKey keyClusterIdx = ((ICFGenKbSchema)schema.getBackingStore()).getFactorySysCluster().newClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );



		if( indexByClusterIdx != null ) {
			if( indexByClusterIdx.containsKey( keyClusterIdx ) ) {
				indexByClusterIdx.get( keyClusterIdx ).remove( pkey );
				if( indexByClusterIdx.get( keyClusterIdx ).size() <= 0 ) {
					indexByClusterIdx.remove( keyClusterIdx );
				}
			}
		}


	}
	public void deepDisposeSysCluster( CFGenKbSysClusterPKey pkey ) {
		ICFGenKbSysClusterObj obj = readCachedSysCluster( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	public ICFGenKbSysClusterObj lockSysCluster( CFGenKbSysClusterPKey pkey ) {
		ICFGenKbSysClusterObj locked = null;
		CFGenKbSysClusterBuff lockBuff = ((ICFGenKbSchema)schema.getBackingStore()).getTableSysCluster().lockDerived( schema.getAuthorization(), pkey );
		if( lockBuff != null ) {
				locked = schema.getSysClusterTableObj().newInstance();
			locked.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactorySysCluster().newPKey() );
			locked.setBuff( lockBuff );
			locked = (ICFGenKbSysClusterObj)locked.realise();
		}
		else {
			throw new CFLibCollisionDetectedException( getClass(), "lockSysCluster", pkey );
		}
		return( locked );
	}

	public List<ICFGenKbSysClusterObj> readAllSysCluster() {
		return( readAllSysCluster( false ) );
	}

	public List<ICFGenKbSysClusterObj> readAllSysCluster( boolean forceRead ) {
		final String S_ProcName = "readAllSysCluster";
		if( ( allSysCluster == null ) || forceRead ) {
			Map<CFGenKbSysClusterPKey, ICFGenKbSysClusterObj> map = new HashMap<CFGenKbSysClusterPKey,ICFGenKbSysClusterObj>();
			allSysCluster = map;
			CFGenKbSysClusterBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableSysCluster().readAllDerived( schema.getAuthorization() );
			CFGenKbSysClusterBuff buff;
			ICFGenKbSysClusterObj obj;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = newInstance();
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactorySysCluster().newPKey() );
				obj.setBuff( buff );
				ICFGenKbSysClusterObj realised = (ICFGenKbSysClusterObj)obj.realise();
			}
		}
		int len = allSysCluster.size();
		ICFGenKbSysClusterObj arr[] = new ICFGenKbSysClusterObj[len];
		Iterator<ICFGenKbSysClusterObj> valIter = allSysCluster.values().iterator();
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
		ArrayList<ICFGenKbSysClusterObj> arrayList = new ArrayList<ICFGenKbSysClusterObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbSysClusterObj> cmp = new Comparator<ICFGenKbSysClusterObj>() {
			public int compare( ICFGenKbSysClusterObj lhs, ICFGenKbSysClusterObj rhs ) {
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
					CFGenKbSysClusterPKey lhsPKey = lhs.getPKey();
					CFGenKbSysClusterPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbSysClusterObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFGenKbSysClusterObj> readCachedAllSysCluster() {
		final String S_ProcName = "readCachedAllSysCluster";
		ArrayList<ICFGenKbSysClusterObj> arrayList = new ArrayList<ICFGenKbSysClusterObj>();
		if( allSysCluster != null ) {
			int len = allSysCluster.size();
			ICFGenKbSysClusterObj arr[] = new ICFGenKbSysClusterObj[len];
			Iterator<ICFGenKbSysClusterObj> valIter = allSysCluster.values().iterator();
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
		Comparator<ICFGenKbSysClusterObj> cmp = new Comparator<ICFGenKbSysClusterObj>() {
			public int compare( ICFGenKbSysClusterObj lhs, ICFGenKbSysClusterObj rhs ) {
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
					CFGenKbSysClusterPKey lhsPKey = lhs.getPKey();
					CFGenKbSysClusterPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public ICFGenKbSysClusterObj readSysClusterByIdIdx( int SingletonId )
	{
		return( readSysClusterByIdIdx( SingletonId,
			false ) );
	}

	public ICFGenKbSysClusterObj readSysClusterByIdIdx( int SingletonId, boolean forceRead )
	{
		CFGenKbSysClusterPKey pkey = ((ICFGenKbSchema)schema.getBackingStore()).getFactorySysCluster().newPKey();
		pkey.setRequiredSingletonId( SingletonId );
		ICFGenKbSysClusterObj obj = readSysCluster( pkey, forceRead );
		return( obj );
	}

	public List<ICFGenKbSysClusterObj> readSysClusterByClusterIdx( long ClusterId )
	{
		return( readSysClusterByClusterIdx( ClusterId,
			false ) );
	}

	public List<ICFGenKbSysClusterObj> readSysClusterByClusterIdx( long ClusterId,
		boolean forceRead )
	{
		final String S_ProcName = "readSysClusterByClusterIdx";
		CFGenKbSysClusterByClusterIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactorySysCluster().newClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		Map<CFGenKbSysClusterPKey, ICFGenKbSysClusterObj> dict;
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< CFGenKbSysClusterByClusterIdxKey,
				Map< CFGenKbSysClusterPKey, ICFGenKbSysClusterObj > >();
		}
		if( ( ! forceRead ) && indexByClusterIdx.containsKey( key ) ) {
			dict = indexByClusterIdx.get( key );
		}
		else {
			dict = new HashMap<CFGenKbSysClusterPKey, ICFGenKbSysClusterObj>();
			ICFGenKbSysClusterObj obj;
			CFGenKbSysClusterBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableSysCluster().readDerivedByClusterIdx( schema.getAuthorization(),
				ClusterId );
			CFGenKbSysClusterBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getSysClusterTableObj().newInstance();
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactorySysCluster().newPKey() );
				obj.setBuff( buff );
				ICFGenKbSysClusterObj realised = (ICFGenKbSysClusterObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByClusterIdx.put( key, dict );
		}
		int len = dict.size();
		ICFGenKbSysClusterObj arr[] = new ICFGenKbSysClusterObj[len];
		Iterator<ICFGenKbSysClusterObj> valIter = dict.values().iterator();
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
		ArrayList<ICFGenKbSysClusterObj> arrayList = new ArrayList<ICFGenKbSysClusterObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbSysClusterObj> cmp = new Comparator<ICFGenKbSysClusterObj>() {
			public int compare( ICFGenKbSysClusterObj lhs, ICFGenKbSysClusterObj rhs ) {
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
					CFGenKbSysClusterPKey lhsPKey = lhs.getPKey();
					CFGenKbSysClusterPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbSysClusterObj> sortedList = arrayList;
		return( sortedList );
	}

	public ICFGenKbSysClusterObj readCachedSysClusterByIdIdx( int SingletonId )
	{
		ICFGenKbSysClusterObj obj = null;
		CFGenKbSysClusterPKey pkey = ((ICFGenKbSchema)schema.getBackingStore()).getFactorySysCluster().newPKey();
		pkey.setRequiredSingletonId( SingletonId );
		obj = readCachedSysCluster( pkey );
		return( obj );
	}

	public List<ICFGenKbSysClusterObj> readCachedSysClusterByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "readCachedSysClusterByClusterIdx";
		CFGenKbSysClusterByClusterIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactorySysCluster().newClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		ArrayList<ICFGenKbSysClusterObj> arrayList = new ArrayList<ICFGenKbSysClusterObj>();
		if( indexByClusterIdx != null ) {
			Map<CFGenKbSysClusterPKey, ICFGenKbSysClusterObj> dict;
			if( indexByClusterIdx.containsKey( key ) ) {
				dict = indexByClusterIdx.get( key );
				int len = dict.size();
				ICFGenKbSysClusterObj arr[] = new ICFGenKbSysClusterObj[len];
				Iterator<ICFGenKbSysClusterObj> valIter = dict.values().iterator();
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
			ICFGenKbSysClusterObj obj;
			Iterator<ICFGenKbSysClusterObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFGenKbSysClusterObj> cmp = new Comparator<ICFGenKbSysClusterObj>() {
			public int compare( ICFGenKbSysClusterObj lhs, ICFGenKbSysClusterObj rhs ) {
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
					CFGenKbSysClusterPKey lhsPKey = lhs.getPKey();
					CFGenKbSysClusterPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public void deepDisposeSysClusterByIdIdx( int SingletonId )
	{
		ICFGenKbSysClusterObj obj = readCachedSysClusterByIdIdx( SingletonId );
		if( obj != null ) {
			obj.forget();
		}
	}

	public void deepDisposeSysClusterByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "deepDisposeSysClusterByClusterIdx";
		ICFGenKbSysClusterObj obj;
		List<ICFGenKbSysClusterObj> arrayList = readCachedSysClusterByClusterIdx( ClusterId );
		if( arrayList != null )  {
			Iterator<ICFGenKbSysClusterObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public ICFGenKbSysClusterObj updateSysCluster( ICFGenKbSysClusterObj Obj ) {
		ICFGenKbSysClusterObj obj = Obj;
		((ICFGenKbSchema)schema.getBackingStore()).getTableSysCluster().updateSysCluster( schema.getAuthorization(),
			Obj.getSysClusterBuff() );
		obj = (ICFGenKbSysClusterObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	public void deleteSysCluster( ICFGenKbSysClusterObj Obj ) {
		ICFGenKbSysClusterObj obj = Obj;
		((ICFGenKbSchema)schema.getBackingStore()).getTableSysCluster().deleteSysCluster( schema.getAuthorization(),
			obj.getSysClusterBuff() );
		Obj.forget();
	}

	public void deleteSysClusterByIdIdx( int SingletonId )
	{
		CFGenKbSysClusterPKey pkey = ((ICFGenKbSchema)schema.getBackingStore()).getFactorySysCluster().newPKey();
		pkey.setRequiredSingletonId( SingletonId );
		ICFGenKbSysClusterObj obj = readSysCluster( pkey );
		if( obj != null ) {
			ICFGenKbSysClusterEditObj editObj = (ICFGenKbSysClusterEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (ICFGenKbSysClusterEditObj)obj.beginEdit();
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
		deepDisposeSysClusterByIdIdx( SingletonId );
	}

	public void deleteSysClusterByClusterIdx( long ClusterId )
	{
		CFGenKbSysClusterByClusterIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactorySysCluster().newClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< CFGenKbSysClusterByClusterIdxKey,
				Map< CFGenKbSysClusterPKey, ICFGenKbSysClusterObj > >();
		}
		if( indexByClusterIdx.containsKey( key ) ) {
			Map<CFGenKbSysClusterPKey, ICFGenKbSysClusterObj> dict = indexByClusterIdx.get( key );
			((ICFGenKbSchema)schema.getBackingStore()).getTableSysCluster().deleteSysClusterByClusterIdx( schema.getAuthorization(),
				ClusterId );
			Iterator<ICFGenKbSysClusterObj> iter = dict.values().iterator();
			ICFGenKbSysClusterObj obj;
			List<ICFGenKbSysClusterObj> toForget = new LinkedList<ICFGenKbSysClusterObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByClusterIdx.remove( key );
		}
		else {
			((ICFGenKbSchema)schema.getBackingStore()).getTableSysCluster().deleteSysClusterByClusterIdx( schema.getAuthorization(),
				ClusterId );
		}
		deepDisposeSysClusterByClusterIdx( ClusterId );
	}
}fcgenkbobj;
