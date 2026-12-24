/*
 *	server.markhome.giai.v1_1.ycf.v3_1.busmodel.busmodel - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 3.1 Generated Business Application Model
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	These driver data files are part of MSS Code Factory 3.1, intended to be used with the Yorkton Code Fractal 3.1 Knowledge Base and executables.
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 3.1 Generated Business Application Model source code components are Licensed under the GiAI Ethical General Public License, Version 1.1 or later,
 *	or under a GiAI Ethical Commercial License purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal requirements
 *	for your product and tool development plans, arranging payment using Canadian legal currency transfer facilities, and receiving your customized Commercial License
 *	granting permission to extend and enhance the licensed code.  The specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 3.1 Generated Business Application Model is an "ethical" project because all of the source code requires that users, developers, integrators, or
 *	distributors of any kind that rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court
 *	of Canada, usually through Canadian Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court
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
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v3_1.busmodel.busmodel;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfsec.cfsec.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfint.cfint.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfsec.cfsecobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfint.cfintobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbam.*;

public class CFBamSubProjectTableObj
	implements ICFBamSubProjectTableObj
{
	protected ICFBamSchemaObj schema;
	private Map<CFIntSubProjectPKey, ICFIntSubProjectObj> members;
	private Map<CFIntSubProjectPKey, ICFIntSubProjectObj> allSubProject;
	private Map< CFIntSubProjectByTenantIdxKey,
		Map<CFIntSubProjectPKey, ICFIntSubProjectObj > > indexByTenantIdx;
	private Map< CFIntSubProjectByTopProjectIdxKey,
		Map<CFIntSubProjectPKey, ICFIntSubProjectObj > > indexByTopProjectIdx;
	private Map< CFIntSubProjectByNameIdxKey,
		ICFIntSubProjectObj > indexByNameIdx;
	public static String TABLE_NAME = "SubProject";
	public static String TABLE_DBNAME = "sprjdef";

	public CFBamSubProjectTableObj() {
		schema = null;
		members = new HashMap<CFIntSubProjectPKey, ICFIntSubProjectObj>();
		allSubProject = null;
		indexByTenantIdx = null;
		indexByTopProjectIdx = null;
		indexByNameIdx = null;
	}

	public CFBamSubProjectTableObj( ICFIntSchemaObj argSchema ) {
		schema = (ICFBamSchemaObj)argSchema;
		members = new HashMap<CFIntSubProjectPKey, ICFIntSubProjectObj>();
		allSubProject = null;
		indexByTenantIdx = null;
		indexByTopProjectIdx = null;
		indexByNameIdx = null;
	}

	public ICFIntSchemaObj getSchema() {
		return( schema );
	}

	public void setSchema( ICFIntSchemaObj value ) {
		schema = (ICFBamSchemaObj)value;
	}

	public String getTableName() {
		return( TABLE_NAME );
	}

	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	public Class getObjQualifyingClass() {
		return( ICFBamTenantObj.class );
	}


	public void minimizeMemory() {
		allSubProject = null;
		indexByTenantIdx = null;
		indexByTopProjectIdx = null;
		indexByNameIdx = null;
		List<ICFIntSubProjectObj> toForget = new LinkedList<ICFIntSubProjectObj>();
		ICFIntSubProjectObj cur = null;
		Iterator<ICFIntSubProjectObj> iter = members.values().iterator();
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
	 *	CFBamSubProjectObj.
	 */
	public ICFIntSubProjectObj newInstance() {
		ICFIntSubProjectObj inst = new CFBamSubProjectObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	CFBamSubProjectObj.
	 */
	public ICFIntSubProjectEditObj newEditInstance( ICFIntSubProjectObj orig ) {
		ICFIntSubProjectEditObj edit = new CFBamSubProjectEditObj( orig );
		return( edit );
	}

	public ICFIntSubProjectObj realiseSubProject( ICFIntSubProjectObj Obj ) {
		ICFIntSubProjectObj obj = Obj;
		CFIntSubProjectPKey pkey = obj.getPKey();
		ICFIntSubProjectObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			ICFIntSubProjectObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				CFIntSubProjectByTenantIdxKey keyTenantIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFIntSubProjectPKey, ICFIntSubProjectObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexByTopProjectIdx != null ) {
				CFIntSubProjectByTopProjectIdxKey keyTopProjectIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newTopProjectIdxKey();
				keyTopProjectIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyTopProjectIdx.setRequiredTopProjectId( keepObj.getRequiredTopProjectId() );
				Map<CFIntSubProjectPKey, ICFIntSubProjectObj > mapTopProjectIdx = indexByTopProjectIdx.get( keyTopProjectIdx );
				if( mapTopProjectIdx != null ) {
					mapTopProjectIdx.remove( keepObj.getPKey() );
					if( mapTopProjectIdx.size() <= 0 ) {
						indexByTopProjectIdx.remove( keyTopProjectIdx );
					}
				}
			}

			if( indexByNameIdx != null ) {
				CFIntSubProjectByNameIdxKey keyNameIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newNameIdxKey();
				keyNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyNameIdx.setRequiredTopProjectId( keepObj.getRequiredTopProjectId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.remove( keyNameIdx );
			}

			keepObj.setBuff( Obj.getBuff() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				CFIntSubProjectByTenantIdxKey keyTenantIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFIntSubProjectPKey, ICFIntSubProjectObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTopProjectIdx != null ) {
				CFIntSubProjectByTopProjectIdxKey keyTopProjectIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newTopProjectIdxKey();
				keyTopProjectIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyTopProjectIdx.setRequiredTopProjectId( keepObj.getRequiredTopProjectId() );
				Map<CFIntSubProjectPKey, ICFIntSubProjectObj > mapTopProjectIdx = indexByTopProjectIdx.get( keyTopProjectIdx );
				if( mapTopProjectIdx != null ) {
					mapTopProjectIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				CFIntSubProjectByNameIdxKey keyNameIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newNameIdxKey();
				keyNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyNameIdx.setRequiredTopProjectId( keepObj.getRequiredTopProjectId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( allSubProject != null ) {
				allSubProject.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allSubProject != null ) {
				allSubProject.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				CFIntSubProjectByTenantIdxKey keyTenantIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFIntSubProjectPKey, ICFIntSubProjectObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTopProjectIdx != null ) {
				CFIntSubProjectByTopProjectIdxKey keyTopProjectIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newTopProjectIdxKey();
				keyTopProjectIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyTopProjectIdx.setRequiredTopProjectId( keepObj.getRequiredTopProjectId() );
				Map<CFIntSubProjectPKey, ICFIntSubProjectObj > mapTopProjectIdx = indexByTopProjectIdx.get( keyTopProjectIdx );
				if( mapTopProjectIdx != null ) {
					mapTopProjectIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				CFIntSubProjectByNameIdxKey keyNameIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newNameIdxKey();
				keyNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyNameIdx.setRequiredTopProjectId( keepObj.getRequiredTopProjectId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	public ICFIntSubProjectObj createSubProject( ICFIntSubProjectObj Obj ) {
		ICFIntSubProjectObj obj = Obj;
		CFIntSubProjectBuff buff = obj.getSubProjectBuff();
		((ICFBamSchema)schema.getBackingStore()).getTableSubProject().createSubProject(
			schema.getAuthorization(),
			buff );
		obj.copyBuffToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	public ICFIntSubProjectObj readSubProject( CFIntSubProjectPKey pkey ) {
		return( readSubProject( pkey, false ) );
	}

	public ICFIntSubProjectObj readSubProject( CFIntSubProjectPKey pkey, boolean forceRead ) {
		ICFIntSubProjectObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			CFIntSubProjectBuff readBuff = ((ICFBamSchema)schema.getBackingStore()).getTableSubProject().readDerivedByIdIdx( schema.getAuthorization(),
				pkey.getRequiredTenantId(),
				pkey.getRequiredId() );
			if( readBuff != null ) {
				obj = schema.getSubProjectTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newPKey() );
				obj.setBuff( readBuff );
				obj = (ICFIntSubProjectObj)obj.realise();
			}
		}
		return( obj );
	}

	public ICFIntSubProjectObj readCachedSubProject( CFIntSubProjectPKey pkey ) {
		ICFIntSubProjectObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	public void reallyDeepDisposeSubProject( ICFIntSubProjectObj obj )
	{
		final String S_ProcName = "CFBamSubProjectTableObj.reallyDeepDisposeSubProject() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		CFIntSubProjectPKey pkey = obj.getPKey();
		ICFIntSubProjectObj existing = readCachedSubProject( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		CFIntSubProjectByTenantIdxKey keyTenantIdx = ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		CFIntSubProjectByTopProjectIdxKey keyTopProjectIdx = ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newTopProjectIdxKey();
		keyTopProjectIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyTopProjectIdx.setRequiredTopProjectId( existing.getRequiredTopProjectId() );

		CFIntSubProjectByNameIdxKey keyNameIdx = ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newNameIdxKey();
		keyNameIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyNameIdx.setRequiredTopProjectId( existing.getRequiredTopProjectId() );
		keyNameIdx.setRequiredName( existing.getRequiredName() );


					schema.getMajorVersionTableObj().deepDisposeMajorVersionBySubProjectIdx( existing.getRequiredTenantId(),
						existing.getRequiredId() );

		if( indexByTenantIdx != null ) {
			if( indexByTenantIdx.containsKey( keyTenantIdx ) ) {
				indexByTenantIdx.get( keyTenantIdx ).remove( pkey );
				if( indexByTenantIdx.get( keyTenantIdx ).size() <= 0 ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}
		}

		if( indexByTopProjectIdx != null ) {
			if( indexByTopProjectIdx.containsKey( keyTopProjectIdx ) ) {
				indexByTopProjectIdx.get( keyTopProjectIdx ).remove( pkey );
				if( indexByTopProjectIdx.get( keyTopProjectIdx ).size() <= 0 ) {
					indexByTopProjectIdx.remove( keyTopProjectIdx );
				}
			}
		}

		if( indexByNameIdx != null ) {
			indexByNameIdx.remove( keyNameIdx );
		}


	}
	public void deepDisposeSubProject( CFIntSubProjectPKey pkey ) {
		ICFIntSubProjectObj obj = readCachedSubProject( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	public ICFIntSubProjectObj lockSubProject( CFIntSubProjectPKey pkey ) {
		ICFIntSubProjectObj locked = null;
		CFIntSubProjectBuff lockBuff = ((ICFBamSchema)schema.getBackingStore()).getTableSubProject().lockDerived( schema.getAuthorization(), pkey );
		if( lockBuff != null ) {
				locked = schema.getSubProjectTableObj().newInstance();
			locked.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newPKey() );
			locked.setBuff( lockBuff );
			locked = (ICFIntSubProjectObj)locked.realise();
		}
		else {
			throw new CFLibCollisionDetectedException( getClass(), "lockSubProject", pkey );
		}
		return( locked );
	}

	public List<ICFIntSubProjectObj> readAllSubProject() {
		return( readAllSubProject( false ) );
	}

	public List<ICFIntSubProjectObj> readAllSubProject( boolean forceRead ) {
		final String S_ProcName = "readAllSubProject";
		if( ( allSubProject == null ) || forceRead ) {
			Map<CFIntSubProjectPKey, ICFIntSubProjectObj> map = new HashMap<CFIntSubProjectPKey,ICFIntSubProjectObj>();
			allSubProject = map;
			CFIntSubProjectBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableSubProject().readAllDerived( schema.getAuthorization() );
			CFIntSubProjectBuff buff;
			ICFIntSubProjectObj obj;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newPKey() );
				obj.setBuff( buff );
				ICFIntSubProjectObj realised = (ICFIntSubProjectObj)obj.realise();
			}
		}
		int len = allSubProject.size();
		ICFIntSubProjectObj arr[] = new ICFIntSubProjectObj[len];
		Iterator<ICFIntSubProjectObj> valIter = allSubProject.values().iterator();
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
		ArrayList<ICFIntSubProjectObj> arrayList = new ArrayList<ICFIntSubProjectObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFIntSubProjectObj> cmp = new Comparator<ICFIntSubProjectObj>() {
			public int compare( ICFIntSubProjectObj lhs, ICFIntSubProjectObj rhs ) {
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
					CFIntSubProjectPKey lhsPKey = lhs.getPKey();
					CFIntSubProjectPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFIntSubProjectObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFIntSubProjectObj> readCachedAllSubProject() {
		final String S_ProcName = "readCachedAllSubProject";
		ArrayList<ICFIntSubProjectObj> arrayList = new ArrayList<ICFIntSubProjectObj>();
		if( allSubProject != null ) {
			int len = allSubProject.size();
			ICFIntSubProjectObj arr[] = new ICFIntSubProjectObj[len];
			Iterator<ICFIntSubProjectObj> valIter = allSubProject.values().iterator();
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
		Comparator<ICFIntSubProjectObj> cmp = new Comparator<ICFIntSubProjectObj>() {
			public int compare( ICFIntSubProjectObj lhs, ICFIntSubProjectObj rhs ) {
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
					CFIntSubProjectPKey lhsPKey = lhs.getPKey();
					CFIntSubProjectPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public ICFIntSubProjectObj readSubProjectByIdIdx( long TenantId,
		long Id )
	{
		return( readSubProjectByIdIdx( TenantId,
			Id,
			false ) );
	}

	public ICFIntSubProjectObj readSubProjectByIdIdx( long TenantId,
		long Id, boolean forceRead )
	{
		CFIntSubProjectPKey pkey = ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		ICFIntSubProjectObj obj = readSubProject( pkey, forceRead );
		return( obj );
	}

	public List<ICFIntSubProjectObj> readSubProjectByTenantIdx( long TenantId )
	{
		return( readSubProjectByTenantIdx( TenantId,
			false ) );
	}

	public List<ICFIntSubProjectObj> readSubProjectByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readSubProjectByTenantIdx";
		CFIntSubProjectByTenantIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<CFIntSubProjectPKey, ICFIntSubProjectObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< CFIntSubProjectByTenantIdxKey,
				Map< CFIntSubProjectPKey, ICFIntSubProjectObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<CFIntSubProjectPKey, ICFIntSubProjectObj>();
			ICFIntSubProjectObj obj;
			CFIntSubProjectBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableSubProject().readDerivedByTenantIdx( schema.getAuthorization(),
				TenantId );
			CFIntSubProjectBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getSubProjectTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newPKey() );
				obj.setBuff( buff );
				ICFIntSubProjectObj realised = (ICFIntSubProjectObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		ICFIntSubProjectObj arr[] = new ICFIntSubProjectObj[len];
		Iterator<ICFIntSubProjectObj> valIter = dict.values().iterator();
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
		ArrayList<ICFIntSubProjectObj> arrayList = new ArrayList<ICFIntSubProjectObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFIntSubProjectObj> cmp = new Comparator<ICFIntSubProjectObj>() {
			public int compare( ICFIntSubProjectObj lhs, ICFIntSubProjectObj rhs ) {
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
					CFIntSubProjectPKey lhsPKey = lhs.getPKey();
					CFIntSubProjectPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFIntSubProjectObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFIntSubProjectObj> readSubProjectByTopProjectIdx( long TenantId,
		long TopProjectId )
	{
		return( readSubProjectByTopProjectIdx( TenantId,
			TopProjectId,
			false ) );
	}

	public List<ICFIntSubProjectObj> readSubProjectByTopProjectIdx( long TenantId,
		long TopProjectId,
		boolean forceRead )
	{
		final String S_ProcName = "readSubProjectByTopProjectIdx";
		CFIntSubProjectByTopProjectIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newTopProjectIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTopProjectId( TopProjectId );
		Map<CFIntSubProjectPKey, ICFIntSubProjectObj> dict;
		if( indexByTopProjectIdx == null ) {
			indexByTopProjectIdx = new HashMap< CFIntSubProjectByTopProjectIdxKey,
				Map< CFIntSubProjectPKey, ICFIntSubProjectObj > >();
		}
		if( ( ! forceRead ) && indexByTopProjectIdx.containsKey( key ) ) {
			dict = indexByTopProjectIdx.get( key );
		}
		else {
			dict = new HashMap<CFIntSubProjectPKey, ICFIntSubProjectObj>();
			ICFIntSubProjectObj obj;
			CFIntSubProjectBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableSubProject().readDerivedByTopProjectIdx( schema.getAuthorization(),
				TenantId,
				TopProjectId );
			CFIntSubProjectBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getSubProjectTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newPKey() );
				obj.setBuff( buff );
				ICFIntSubProjectObj realised = (ICFIntSubProjectObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTopProjectIdx.put( key, dict );
		}
		int len = dict.size();
		ICFIntSubProjectObj arr[] = new ICFIntSubProjectObj[len];
		Iterator<ICFIntSubProjectObj> valIter = dict.values().iterator();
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
		ArrayList<ICFIntSubProjectObj> arrayList = new ArrayList<ICFIntSubProjectObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFIntSubProjectObj> cmp = new Comparator<ICFIntSubProjectObj>() {
			public int compare( ICFIntSubProjectObj lhs, ICFIntSubProjectObj rhs ) {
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
					CFIntSubProjectPKey lhsPKey = lhs.getPKey();
					CFIntSubProjectPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFIntSubProjectObj> sortedList = arrayList;
		return( sortedList );
	}

	public ICFIntSubProjectObj readSubProjectByNameIdx( long TenantId,
		long TopProjectId,
		String Name )
	{
		return( readSubProjectByNameIdx( TenantId,
			TopProjectId,
			Name,
			false ) );
	}

	public ICFIntSubProjectObj readSubProjectByNameIdx( long TenantId,
		long TopProjectId,
		String Name, boolean forceRead )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< CFIntSubProjectByNameIdxKey,
				ICFIntSubProjectObj >();
		}
		CFIntSubProjectByNameIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTopProjectId( TopProjectId );
		key.setRequiredName( Name );
		ICFIntSubProjectObj obj = null;
		if( ( ! forceRead ) && indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
		}
		else {
			CFIntSubProjectBuff buff = ((ICFBamSchema)schema.getBackingStore()).getTableSubProject().readDerivedByNameIdx( schema.getAuthorization(),
				TenantId,
				TopProjectId,
				Name );
			if( buff != null ) {
				obj = schema.getSubProjectTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newPKey() );
				obj.setBuff( buff );
				obj = (ICFIntSubProjectObj)obj.realise();
			}
		}
		return( obj );
	}

	public ICFIntSubProjectObj readCachedSubProjectByIdIdx( long TenantId,
		long Id )
	{
		ICFIntSubProjectObj obj = null;
		CFIntSubProjectPKey pkey = ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		obj = readCachedSubProject( pkey );
		return( obj );
	}

	public List<ICFIntSubProjectObj> readCachedSubProjectByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedSubProjectByTenantIdx";
		CFIntSubProjectByTenantIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<ICFIntSubProjectObj> arrayList = new ArrayList<ICFIntSubProjectObj>();
		if( indexByTenantIdx != null ) {
			Map<CFIntSubProjectPKey, ICFIntSubProjectObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				ICFIntSubProjectObj arr[] = new ICFIntSubProjectObj[len];
				Iterator<ICFIntSubProjectObj> valIter = dict.values().iterator();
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
			ICFIntSubProjectObj obj;
			Iterator<ICFIntSubProjectObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFIntSubProjectObj> cmp = new Comparator<ICFIntSubProjectObj>() {
			public int compare( ICFIntSubProjectObj lhs, ICFIntSubProjectObj rhs ) {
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
					CFIntSubProjectPKey lhsPKey = lhs.getPKey();
					CFIntSubProjectPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFIntSubProjectObj> readCachedSubProjectByTopProjectIdx( long TenantId,
		long TopProjectId )
	{
		final String S_ProcName = "readCachedSubProjectByTopProjectIdx";
		CFIntSubProjectByTopProjectIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newTopProjectIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTopProjectId( TopProjectId );
		ArrayList<ICFIntSubProjectObj> arrayList = new ArrayList<ICFIntSubProjectObj>();
		if( indexByTopProjectIdx != null ) {
			Map<CFIntSubProjectPKey, ICFIntSubProjectObj> dict;
			if( indexByTopProjectIdx.containsKey( key ) ) {
				dict = indexByTopProjectIdx.get( key );
				int len = dict.size();
				ICFIntSubProjectObj arr[] = new ICFIntSubProjectObj[len];
				Iterator<ICFIntSubProjectObj> valIter = dict.values().iterator();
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
			ICFIntSubProjectObj obj;
			Iterator<ICFIntSubProjectObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFIntSubProjectObj> cmp = new Comparator<ICFIntSubProjectObj>() {
			public int compare( ICFIntSubProjectObj lhs, ICFIntSubProjectObj rhs ) {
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
					CFIntSubProjectPKey lhsPKey = lhs.getPKey();
					CFIntSubProjectPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public ICFIntSubProjectObj readCachedSubProjectByNameIdx( long TenantId,
		long TopProjectId,
		String Name )
	{
		ICFIntSubProjectObj obj = null;
		CFIntSubProjectByNameIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTopProjectId( TopProjectId );
		key.setRequiredName( Name );
		if( indexByNameIdx != null ) {
			if( indexByNameIdx.containsKey( key ) ) {
				obj = indexByNameIdx.get( key );
			}
			else {
				Iterator<ICFIntSubProjectObj> valIter = members.values().iterator();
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
			Iterator<ICFIntSubProjectObj> valIter = members.values().iterator();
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

	public void deepDisposeSubProjectByIdIdx( long TenantId,
		long Id )
	{
		ICFIntSubProjectObj obj = readCachedSubProjectByIdIdx( TenantId,
				Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	public void deepDisposeSubProjectByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeSubProjectByTenantIdx";
		ICFIntSubProjectObj obj;
		List<ICFIntSubProjectObj> arrayList = readCachedSubProjectByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<ICFIntSubProjectObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeSubProjectByTopProjectIdx( long TenantId,
		long TopProjectId )
	{
		final String S_ProcName = "deepDisposeSubProjectByTopProjectIdx";
		ICFIntSubProjectObj obj;
		List<ICFIntSubProjectObj> arrayList = readCachedSubProjectByTopProjectIdx( TenantId,
				TopProjectId );
		if( arrayList != null )  {
			Iterator<ICFIntSubProjectObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeSubProjectByNameIdx( long TenantId,
		long TopProjectId,
		String Name )
	{
		ICFIntSubProjectObj obj = readCachedSubProjectByNameIdx( TenantId,
				TopProjectId,
				Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	public ICFIntSubProjectObj updateSubProject( ICFIntSubProjectObj Obj ) {
		ICFIntSubProjectObj obj = Obj;
		((ICFBamSchema)schema.getBackingStore()).getTableSubProject().updateSubProject( schema.getAuthorization(),
			Obj.getSubProjectBuff() );
		obj = (ICFIntSubProjectObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	public void deleteSubProject( ICFIntSubProjectObj Obj ) {
		ICFIntSubProjectObj obj = Obj;
		((ICFBamSchema)schema.getBackingStore()).getTableSubProject().deleteSubProject( schema.getAuthorization(),
			obj.getSubProjectBuff() );
		Obj.forget();
	}

	public void deleteSubProjectByIdIdx( long TenantId,
		long Id )
	{
		CFIntSubProjectPKey pkey = ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		ICFIntSubProjectObj obj = readSubProject( pkey );
		if( obj != null ) {
			ICFIntSubProjectEditObj editObj = (ICFIntSubProjectEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (ICFIntSubProjectEditObj)obj.beginEdit();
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
		deepDisposeSubProjectByIdIdx( TenantId,
				Id );
	}

	public void deleteSubProjectByTenantIdx( long TenantId )
	{
		CFIntSubProjectByTenantIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< CFIntSubProjectByTenantIdxKey,
				Map< CFIntSubProjectPKey, ICFIntSubProjectObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<CFIntSubProjectPKey, ICFIntSubProjectObj> dict = indexByTenantIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableSubProject().deleteSubProjectByTenantIdx( schema.getAuthorization(),
				TenantId );
			Iterator<ICFIntSubProjectObj> iter = dict.values().iterator();
			ICFIntSubProjectObj obj;
			List<ICFIntSubProjectObj> toForget = new LinkedList<ICFIntSubProjectObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTenantIdx.remove( key );
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableSubProject().deleteSubProjectByTenantIdx( schema.getAuthorization(),
				TenantId );
		}
		deepDisposeSubProjectByTenantIdx( TenantId );
	}

	public void deleteSubProjectByTopProjectIdx( long TenantId,
		long TopProjectId )
	{
		CFIntSubProjectByTopProjectIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newTopProjectIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTopProjectId( TopProjectId );
		if( indexByTopProjectIdx == null ) {
			indexByTopProjectIdx = new HashMap< CFIntSubProjectByTopProjectIdxKey,
				Map< CFIntSubProjectPKey, ICFIntSubProjectObj > >();
		}
		if( indexByTopProjectIdx.containsKey( key ) ) {
			Map<CFIntSubProjectPKey, ICFIntSubProjectObj> dict = indexByTopProjectIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableSubProject().deleteSubProjectByTopProjectIdx( schema.getAuthorization(),
				TenantId,
				TopProjectId );
			Iterator<ICFIntSubProjectObj> iter = dict.values().iterator();
			ICFIntSubProjectObj obj;
			List<ICFIntSubProjectObj> toForget = new LinkedList<ICFIntSubProjectObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTopProjectIdx.remove( key );
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableSubProject().deleteSubProjectByTopProjectIdx( schema.getAuthorization(),
				TenantId,
				TopProjectId );
		}
		deepDisposeSubProjectByTopProjectIdx( TenantId,
				TopProjectId );
	}

	public void deleteSubProjectByNameIdx( long TenantId,
		long TopProjectId,
		String Name )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< CFIntSubProjectByNameIdxKey,
				ICFIntSubProjectObj >();
		}
		CFIntSubProjectByNameIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactorySubProject().newNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTopProjectId( TopProjectId );
		key.setRequiredName( Name );
		ICFIntSubProjectObj obj = null;
		if( indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableSubProject().deleteSubProjectByNameIdx( schema.getAuthorization(),
				TenantId,
				TopProjectId,
				Name );
			obj.forget();
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableSubProject().deleteSubProjectByNameIdx( schema.getAuthorization(),
				TenantId,
				TopProjectId,
				Name );
		}
		deepDisposeSubProjectByNameIdx( TenantId,
				TopProjectId,
				Name );
	}
}
